package utn.backend.logistica.service.ruta;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import utn.backend.logistica.config.RutasProperties;
import utn.backend.logistica.dto.response.RutasTentativasDTO.RutaTentativaDTO;
import utn.backend.logistica.dto.response.RutasTentativasDTO.TramoTentativoDTO;
import utn.backend.logistica.dto.response.SolicitudDTO;
import utn.backend.logistica.dto.response.UbicacionDTO;
import utn.backend.logistica.dto.response.external.CamionesAptosDTO;
import utn.backend.logistica.dto.response.external.DistanceMatrixResponseDTO;
import utn.backend.logistica.entity.Deposito;
import utn.backend.logistica.entity.Ubicacion;
import utn.backend.logistica.entity.enums.TipoTramo;
import utn.backend.logistica.entity.enums.TipoUbicacion;
import utn.backend.logistica.service.deposito.DepositoServiceImpl;
import utn.backend.logistica.service.external.distanceMatrix.DistanceMatrixService;
import utn.backend.logistica.service.external.flota.FlotaService;
import utn.backend.logistica.service.external.solicitudes.SolicitudesService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Servicio alternativo para generar rutas tentativas (no modifica la clase existente).
 * Genera: ruta directa y rutas pasando por cada depósito candidato.
 */
@Service
@RequiredArgsConstructor
public class RutasTentativasGeneratorService {

    private final DistanceMatrixService distanceMatrixService;
    private final DepositoServiceImpl depositoServiceImpl;
    private final FlotaService flotaService;
    private final SolicitudesService solicitudesService;
    private final RutasProperties rutasProperties;

    public List<RutaTentativaDTO> generarRutas(Ubicacion origen, Ubicacion destino, Integer solicitudId) {
        List<Deposito> depositos = depositoServiceImpl.obtenerDepositos();
        var directMatrix = distanceMatrixService.calcularDistancia(origen.getDireccion(), destino.getDireccion());
        if (directMatrix == null || directMatrix.rows().isEmpty()) {
            throw new IllegalStateException("No se pudo obtener distancia directa entre origen y destino");
        }
        DistanceMatrixResponseDTO.Element directElem = directMatrix.rows().get(0).elements().get(0);
        long directSec = directElem.duration().value();
        Optional<double[]> origenLatLng = Optional.of(new double[]{origen.getLatitud(), origen.getLongitud()});
        Optional<double[]> destinoLatLng = Optional.of(new double[]{destino.getLatitud(), destino.getLongitud()});

        //find peso y volumen from solicitudId
        SolicitudDTO solicitud = solicitudesService.getSolicitudById(solicitudId);
        double peso = solicitud != null && solicitud.contenedor() != null ? solicitud.contenedor().peso() : 0d;
        double volumen = solicitud != null && solicitud.contenedor() != null ? solicitud.contenedor().volumen() : 0d;

        List<RutaTentativaDTO> rutas = new ArrayList<>();
        int idCounter = 1;
        // Ruta directa
        addDirectRoute(origen, destino, directElem, rutas, idCounter++, peso, volumen, solicitud);
        // Filtrar depósitos candidatos
        List<Deposito> candidatos = new ArrayList<>();
        for (Deposito d : depositos) {
            String depStr = depositoToString(d);
            if (depStr == null || depStr.isBlank()) continue;
            var m1 = distanceMatrixService.calcularDistancia(origen.getDireccion(), depStr);
            var m2 = distanceMatrixService.calcularDistancia(depStr, destino.getDireccion());
            if (m1 == null || m2 == null || m1.rows().isEmpty() || m2.rows().isEmpty()) continue;
            var e1 = m1.rows().get(0).elements().get(0);
            var e2 = m2.rows().get(0).elements().get(0);
            long sec1 = e1.duration().value();
            long sec2 = e2.duration().value();
            boolean passesTime = (sec1 + sec2) <= rutasProperties.getMaxDetourFactor() * (double) directSec;
            boolean passesLateral = true;
            Optional<double[]> depLatLng = getDepositoLatLng(d);
            if (origenLatLng.isPresent() && destinoLatLng.isPresent() && depLatLng.isPresent()) {
                double[] a = origenLatLng.get();
                double[] b = destinoLatLng.get();
                double[] c = depLatLng.get();
                double lateralKm = lateralDistanceKm(a[0], a[1], b[0], b[1], c[0], c[1]);
                if (lateralKm > rutasProperties.getMaxLateralDetourKm()) passesLateral = false;
            }
            if (passesTime && passesLateral) candidatos.add(d);
        }
        int maxDepositos = Math.max(0, rutasProperties.getMaxDepositosPorRuta());
        if (maxDepositos > 0 && !candidatos.isEmpty()) {
            List<List<Deposito>> perms = new ArrayList<>();
            generatePermutations(candidatos, maxDepositos, perms);
            for (List<Deposito> perm : perms) {
                List<Ubicacion> path = new ArrayList<>();
                path.add(origen);
                for (Deposito d : perm) path.add(d.getUbicacion());
                path.add(destino);
                double costoTotal = 0.0;
                long duracionTotalMin = 0L;
                boolean ok = true;
                List<TramoTentativoDTO> tramos = new ArrayList<>();
                for (int i = 0; i < path.size() - 1; i++) {
                    String a = path.get(i).getDireccion();
                    String b = path.get(i + 1).getDireccion();
                    var m = distanceMatrixService.calcularDistancia(a, b);
                    if (m == null || m.rows().isEmpty()) {
                        ok = false;
                        break;
                    }
                    var elem = m.rows().get(0).elements().get(0);
                    long seconds = elem.duration().value();
                    long durMin = (seconds + 59) / 60;
                    double meters = elem.distance().value();
                    double km = meters / 1000.0;
                    double costoTramo = calculateCostoTramo(km, peso, volumen, solicitud);
                    TramoTentativoDTO tramo = TramoTentativoDTO.builder()
                            .origen(UbicacionDTO.builder()
                                    .direccion(a)
                                    .latitud(path.get(i).getLatitud())
                                    .longitud(path.get(i).getLongitud())
                                    .tipo(i == 0 ? TipoUbicacion.ORIGEN : TipoUbicacion.DEPOSITO)
                                    .build())
                            .destino(UbicacionDTO.builder()
                                    .direccion(b)
                                    .latitud(path.get(i + 1).getLatitud())
                                    .longitud(path.get(i + 1).getLongitud())
                                    .tipo(i == path.size() - 2 ? TipoUbicacion.DESTINO : TipoUbicacion.DEPOSITO)
                                    .build())
                            .tipo(i == 0 ? TipoTramo.ORIGEN_A_DEPOSITO :
                                    (i == path.size() - 2 ? TipoTramo.DEPOSITO_A_DESTINO : TipoTramo.DEPOSITO_A_DEPOSITO))
                            .distanciaText(elem.distance().text())
                            .distanciaKm(km)
                            .duracionText(elem.duration().text())
                            .duracionMin(durMin)
                            .costoEstimado(costoTramo)
                            .build();
                    tramos.add(tramo);
                    costoTotal += costoTramo;
                    duracionTotalMin += durMin;
                }
                if (!ok) continue;
                long totalSeconds = duracionTotalMin * 60;
                if (totalSeconds <= rutasProperties.getMaxDetourFactor() * (double) directElem.duration().value()) {
                    rutas.add(RutaTentativaDTO.builder()
                            .idRutaTentativa(idCounter++)
                            .tramos(tramos)
                            .costoTotal(costoTotal)
                            .duracionTotalMin(duracionTotalMin)
                            .build());
                }
            }
        }
        return rutas;
    }

    private double calculateCostoTramo(double distanciaKm, double peso, double volumen, SolicitudDTO solicitudDTO) {
        // distanciaKm en km
        // Fórmula estimada (README_TPI_2025.md):
        // cargoGestionPorTramo + (costoKmPromedio * distanciaKm)
        // + (consumoPromedioKm * distanciaKm * precioLitro)
        // + costoEstadiaEstimado (si aplica)


        CamionesAptosDTO dto = flotaService.getCamionesAptos(peso, volumen);
        double costoPromedio = dto.camiones().stream()
                .mapToDouble(c -> c.costoBaseKm() != null ? c.costoBaseKm() : 0d)
                .average()
                .orElse(0d);
        double consumoPromedio = dto.camiones().stream()
                .mapToDouble(c -> c.consumoCombustiblePromedio() != null ? c.consumoCombustiblePromedio() : 0d)
                .average()
                .orElse(0d);

        double cargoGestionPorTramo = solicitudDTO.tarifa().cargoGestionPorTramo() != null ? solicitudDTO.tarifa().cargoGestionPorTramo() : 0d;
        double precioLitro = solicitudDTO.tarifa().precioLitroCombustible() != null ? solicitudDTO.tarifa().precioLitroCombustible() : 0d;


        // CALCULO DE COSTO ESTIMADO
        double costoEstimado = cargoGestionPorTramo
                + (costoPromedio * distanciaKm)
                + (consumoPromedio * distanciaKm * precioLitro);

        return costoEstimado;
    }

    private void addDirectRoute(Ubicacion origen, Ubicacion destino, DistanceMatrixResponseDTO.Element elem, List<RutaTentativaDTO> rutas, int id, double peso, double volumen, SolicitudDTO solicitud) {
        long seconds = elem.duration().value();
        long durMin = (seconds + 59) / 60;
        double km = elem.distance().value() / 1000.0;
        double costoTramo = calculateCostoTramo(km, peso, volumen, solicitud);

        TramoTentativoDTO directo = TramoTentativoDTO.builder()
                .origen(UbicacionDTO.builder()
                        .direccion(origen.getDireccion())
                        .latitud(origen.getLatitud())
                        .longitud(origen.getLongitud())
                        .tipo(TipoUbicacion.ORIGEN)
                        .build())
                .destino(UbicacionDTO.builder()
                        .direccion(destino.getDireccion())
                        .latitud(destino.getLatitud())
                        .longitud(destino.getLongitud())
                        .tipo(TipoUbicacion.DESTINO)
                        .build())
                .tipo(TipoTramo.ORIGEN_A_DESTINO)
                .distanciaText(elem.distance().text())
                .distanciaKm(km)
                .duracionText(elem.duration().text())
                .duracionMin(durMin)
                .costoEstimado(costoTramo)
                .build();
        rutas.add(RutaTentativaDTO.builder()
                .idRutaTentativa(id)
                .tramos(List.of(directo))
                .costoTotal(costoTramo)
                .duracionTotalMin(durMin)
                .build());
    }

    // permutaciones ordenadas de 1..maxSize
    private void generatePermutations(List<Deposito> items, int maxSize, List<List<Deposito>> out) {
        int n = items.size();
        boolean[] used = new boolean[n];
        for (int size = 1; size <= Math.min(maxSize, n); size++)
            backtrackPermute(items, size, used, new ArrayList<>(), out);
    }

    private void backtrackPermute(List<Deposito> items, int targetSize, boolean[] used, List<Deposito> cur, List<List<Deposito>> out) {
        if (cur.size() == targetSize) {
            out.add(new ArrayList<>(cur));
            return;
        }
        for (int i = 0; i < items.size(); i++) {
            if (used[i]) continue;
            used[i] = true;
            cur.add(items.get(i));
            backtrackPermute(items, targetSize, used, cur, out);
            cur.remove(cur.size() - 1);
            used[i] = false;
        }
    }

    private Optional<double[]> getDepositoLatLng(Deposito d) {
        if (d == null) return Optional.empty();
        if (d.getLatitud() != null && d.getLongitud() != null)
            return Optional.of(new double[]{d.getLatitud(), d.getLongitud()});
        if (d.getUbicacion() != null && d.getUbicacion().getLatitud() != null && d.getUbicacion().getLongitud() != null)
            return Optional.of(new double[]{d.getUbicacion().getLatitud(), d.getUbicacion().getLongitud()});
        return Optional.empty();
    }

    private String depositoToString(Deposito d) {
        if (d == null) return "";
        if (d.getUbicacion() != null && d.getUbicacion().getDireccion() != null) return d.getUbicacion().getDireccion();
        if (d.getDireccion() != null) return d.getDireccion();
        if (d.getLatitud() != null && d.getLongitud() != null) return d.getLatitud() + "," + d.getLongitud();
        return "";
    }

    /*private Optional<Deposito> findDepositoByString(List<Deposito> combo, String s) {
        if (s == null) return Optional.empty();
        for (Deposito d : combo) {
            String ds = depositoToString(d);
            if (ds != null && ds.equals(s)) return Optional.of(d);
        }
        return Optional.empty();
    }*/

    private double lateralDistanceKm(double latA, double lonA, double latB, double lonB, double latC, double lonC) {
        double rlatA = Math.toRadians(latA);
        double rlonA = Math.toRadians(lonA);
        double rlatB = Math.toRadians(latB);
        double rlonB = Math.toRadians(lonB);
        double rlatC = Math.toRadians(latC);
        double rlonC = Math.toRadians(lonC);
        double xA = rlonA * Math.cos((rlatA + rlatB) / 2.0);
        double yA = rlatA;
        double xB = rlonB * Math.cos((rlatA + rlatB) / 2.0);
        double yB = rlatB;
        double xC = rlonC * Math.cos((rlatA + rlatB) / 2.0);
        double yC = rlatC;
        double dx = xB - xA;
        double dy = yB - yA;
        if (dx == 0 && dy == 0) return haversineKm(latA, lonA, latC, lonC);
        double t = ((xC - xA) * dx + (yC - yA) * dy) / (dx * dx + dy * dy);
        t = Math.max(0, Math.min(1, t));
        double projX = xA + t * dx;
        double projY = yA + t * dy;
        double projLon = projX / Math.cos((rlatA + rlatB) / 2.0);
        double projLat = projY;
        return haversineKm(Math.toDegrees(projLat), Math.toDegrees(projLon), latC, lonC);
    }

    private double haversineKm(double lat1, double lon1, double lat2, double lon2) {
        final int R = 6371;
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) * Math.sin(dLon / 2) * Math.sin(dLon / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return R * c;
    }
}

