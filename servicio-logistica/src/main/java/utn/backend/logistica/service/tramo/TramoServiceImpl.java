package utn.backend.logistica.service.tramo;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import utn.backend.logistica.dto.response.SolicitudDTO;
import utn.backend.logistica.dto.response.TramoResponseDTO;
import utn.backend.logistica.dto.response.external.CamionesAptosDTO.CamionResponseDTO;
import utn.backend.logistica.entity.Estadia;
import utn.backend.logistica.entity.Tramo;
import utn.backend.logistica.entity.enums.EstadoTramo;
import utn.backend.logistica.entity.enums.TipoTramo;
import utn.backend.logistica.entity.enums.TipoUbicacion;
import utn.backend.logistica.mapper.TramoMapper;
import utn.backend.logistica.repository.TramoRepository;
import utn.backend.logistica.service.deposito.DepositoService;
import utn.backend.logistica.service.estadia.EstadiaService;
import utn.backend.logistica.service.external.flota.FlotaService;
import utn.backend.logistica.service.external.solicitudes.SolicitudesService;
import utn.backend.logistica.service.ruta.RutasService;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class TramoServiceImpl implements TramoService {

    private final DepositoService depositoService;
    private final EstadiaService estadiaService;
    private final RutasService rutasService;
    private final FlotaService flotaService;
    private final SolicitudesService solicitudesService;
    private final TramoRepository tramoRepository;

    @Override
    @Transactional
    public TramoResponseDTO asignarCamion(Integer idTramo, Integer idCamion) {
        Tramo tramo = tramoRepository.findById(idTramo)
                .orElseThrow(() -> new EntityNotFoundException("Tramo no encontrado con id: " + idTramo));

        tramo.setIdCamion(idCamion);
        Tramo tramoActualizado = tramoRepository.save(tramo);
        log.info("Camión con id {} asignado al tramo con id {}", idCamion, idTramo);
        return TramoMapper.toTramoDTO(tramoActualizado);

    }

    @Override
    @Transactional
    public TramoResponseDTO finalizarTramo(Integer idTramo) {
        Tramo tramo = tramoRepository.findById(idTramo)
                .orElseThrow(() -> new EntityNotFoundException("Tramo no encontrado con id: " + idTramo));

        tramo.setEstado(EstadoTramo.COMPLETADO);
        tramo.setFechaHoraFin(LocalDateTime.now());
        double costoTotalTramo = calcularCostoRealTramo(tramo);
        tramo.setCostoReal(costoTotalTramo);

        Tramo tramoActualizado = tramoRepository.save(tramo);
        log.info("Tramo con id {} finalizado", idTramo);

        //fin de ruta
        if (tramo.getTipo() == TipoTramo.ORIGEN_A_DESTINO || tramo.getTipo() == TipoTramo.DEPOSITO_A_DESTINO) {
            rutasService.procesarFinViaje(tramo.getRuta());
        }

        //si es deposito crear estadia
        if (tramo.getUbicacionDestino().getTipo() == TipoUbicacion.DEPOSITO) {
            estadiaService.crearEstadia(tramo.getUbicacionDestino().getId(), tramo.getIdCamion());
            log.info("Estadía creada para el camión con id {} en el depósito con id {}", tramo.getIdCamion(), tramo.getUbicacionDestino().getId());
        }

        return TramoMapper.toTramoDTO(tramoActualizado);
    }

    @Override
    @Transactional
    public TramoResponseDTO iniciarTramo(Integer idTramo) {
        Tramo tramo = tramoRepository.findById(idTramo)
                .orElseThrow(() -> new EntityNotFoundException("Tramo no encontrado con id: " + idTramo));

        //revisar que el camion este en el deposito origen
        if (tramo.getUbicacionOrigen().getTipo() == TipoUbicacion.DEPOSITO) {
            SolicitudDTO solicitud = solicitudesService.getSolicitudByRutaId(tramo.getRuta().getId());
            Estadia estadia = estadiaService.findByDepositoYContenedor(tramo.getUbicacionOrigen().getId(), solicitud.contenedor().idContenedor());
            estadiaService.finalizarEstadia(estadia.getId());
        }

        tramo.setEstado(EstadoTramo.EN_TRANSITO);
        tramo.setFechaHoraInicio(LocalDateTime.now());
        Tramo tramoActualizado = tramoRepository.save(tramo);
        log.info("Tramo con id {} iniciado", idTramo);
        return TramoMapper.toTramoDTO(tramoActualizado);
    }


    private Double calcularCostoRealTramo(Tramo tramo) {
        /* costoRealTramo = cargoGestionPorTramo + (costoKmCamion * distanciaKm) + (consumoCamion * distanciaKm * precioLitro) */

        SolicitudDTO solicitud = solicitudesService.getSolicitudByRutaId(tramo.getRuta().getId());

        Double cargoGestionPorTramo = solicitud.tarifa().cargoGestionPorTramo();
        Double precioLitro = solicitud.tarifa().precioLitroCombustible();
        Double distanciaKmReal = tramo.getDistanciaKm();

        CamionResponseDTO camion = flotaService.getCamionPorId(tramo.getIdCamion());
        Double costoKmCamion = camion.costoBaseKm();
        Double consumoCamion = camion.consumoCombustiblePromedio();

        Double costoRealTramo = cargoGestionPorTramo
                + (costoKmCamion * distanciaKmReal)
                + (consumoCamion * distanciaKmReal * precioLitro);

        return costoRealTramo;
    }
}
