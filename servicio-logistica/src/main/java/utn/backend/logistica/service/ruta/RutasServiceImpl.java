package utn.backend.logistica.service.ruta;

import com.github.benmanes.caffeine.cache.Cache;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import utn.backend.logistica.dto.request.RutaDTO;
import utn.backend.logistica.dto.response.RutaResponseDTO;
import utn.backend.logistica.dto.response.RutasTentativasDTO;
import utn.backend.logistica.dto.response.RutasTentativasDTO.RutaTentativaDTO;
import utn.backend.logistica.dto.response.UbicacionDTO;
import utn.backend.logistica.entity.Estadia;
import utn.backend.logistica.entity.Ruta;
import utn.backend.logistica.entity.Tramo;
import utn.backend.logistica.entity.Ubicacion;
import utn.backend.logistica.entity.enums.TipoUbicacion;
import utn.backend.logistica.mapper.RutaMapper;
import utn.backend.logistica.mapper.TramoMapper;
import utn.backend.logistica.repository.RutaRepository;
import utn.backend.logistica.service.estadia.EstadiaService;
import utn.backend.logistica.service.external.solicitudes.SolicitudesService;
import utn.backend.logistica.service.ubicacion.UbicacionService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class RutasServiceImpl implements RutasService {

    private final RutaRepository rutaRepository;
    private final UbicacionService ubicacionService;
    private final EstadiaService estadiaService;
    private final SolicitudesService solicitudesService;
    private final RutasTentativasGeneratorService rutasTentativasGeneratorService;
    private final Cache<Integer, RutasTentativasDTO> cacheRutasTentativas;

    @Override
    public RutasTentativasDTO consultarRutasTentativas(Integer solicitudId) {
        Ruta ruta = rutaRepository.findById(solicitudId)
                .orElseThrow(() -> new EntityNotFoundException("Ruta no encontrada con solicitud : " + solicitudId));

        Ubicacion origen = ruta.getUbicacionOrigen();
        Ubicacion destino = ruta.getUbicacionDestino();

        RutasTentativasDTO cached = cacheRutasTentativas.getIfPresent(solicitudId);
        if (cached != null) {
            log.info("Cache hit - rutas tentativas para solicitud: {}", solicitudId);
            return cached;
        }

        List<RutaTentativaDTO> rutas = rutasTentativasGeneratorService.generarRutas(origen, destino, solicitudId);
        log.info("Rutas tentativas generadas: {}", rutas.size());


        RutasTentativasDTO dto = RutasTentativasDTO.builder()
                .ubicacionOrigen(origen.getDireccion())
                .ubicacionDestino(destino.getDireccion())
                .rutas(rutas)
                .build();

        cacheRutasTentativas.put(solicitudId, dto);

        return dto;
    }

    @Transactional
    @Override
    public RutaResponseDTO crearRuta(RutaDTO rutaDTO) {

        UbicacionDTO origenDTO = UbicacionDTO.builder()
                .direccion(rutaDTO.ubicacionOrigen().direccion())
                .latitud(rutaDTO.ubicacionOrigen().latitud())
                .longitud(rutaDTO.ubicacionOrigen().longitud())
                .tipo(TipoUbicacion.ORIGEN)
                .build();
        UbicacionDTO destinoDTO = UbicacionDTO.builder()
                .direccion(rutaDTO.ubicacionDestino().direccion())
                .latitud(rutaDTO.ubicacionDestino().latitud())
                .longitud(rutaDTO.ubicacionDestino().longitud())
                .tipo(TipoUbicacion.DESTINO)
                .build();
        Ubicacion ubicacionOrigen = ubicacionService.save(origenDTO);
        Ubicacion ubicacionDestino = ubicacionService.save(destinoDTO);

        Ruta ruta = Ruta.builder()
                .ubicacionOrigen(ubicacionOrigen)
                .ubicacionDestino(ubicacionDestino)
                .build();

        ruta = rutaRepository.save(ruta);
        log.info("Ruta creada: {}", ruta.getId());

        return RutaMapper.toRutaResponseDTO(ruta);
    }

    @Override
    @Transactional
    public RutaResponseDTO asignarRutaTentativa(Integer solicitudId, Integer rutaTentativaId) {
        Ruta ruta = rutaRepository.findById(solicitudId)
                .orElseThrow(() -> new EntityNotFoundException("Ruta no encontrada con solicitud : " + solicitudId));

        RutasTentativasDTO rutasTentativasDTO = cacheRutasTentativas.getIfPresent(solicitudId);
        if (rutasTentativasDTO == null) {
            throw new EntityNotFoundException("No se encontraron rutas tentativas para la solicitud: " + solicitudId);
        }

        RutaTentativaDTO rutaTentativaSeleccionada = rutasTentativasDTO.rutas().stream()
                .filter(r -> r.idRutaTentativa().equals(rutaTentativaId))
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException("Ruta tentativa no encontrada con id: " + rutaTentativaId));


        Ruta finalRuta = ruta;
        ruta.setTramos(rutaTentativaSeleccionada.tramos().stream()
                .map(tramoDTO -> {
                    Ubicacion ubicacionOrigen = obtenerUbicacion(tramoDTO.origen());
                    Ubicacion ubicacionDestino = obtenerUbicacion(tramoDTO.destino());
                    return TramoMapper.toTramoEntity(tramoDTO, rutaTentativaSeleccionada, finalRuta, ubicacionOrigen, ubicacionDestino);
                })
                .collect(Collectors.toList()));


        ruta = rutaRepository.save(ruta);
        solicitudesService.asignarRutaASolicitud(solicitudId, ruta.getId());
        log.info("Ruta tentativa asignada a la solicitud: {}", solicitudId);

        return RutaMapper.toRutaResponseDTO(ruta);
    }

    private Ubicacion obtenerUbicacion(UbicacionDTO ubicacionDTO) {
        Ubicacion ubicacion = ubicacionService
                .obtenerUbicacionPorDireccion(ubicacionDTO.direccion());
        if (ubicacion == null) {
            ubicacion = ubicacionService.save(ubicacionDTO);
        }
        return ubicacion;
    }

    @Override
    @Transactional
    public void procesarFinViaje(Ruta ruta) {

        // ESTADIAS + TRAMO + OTROS COSTOS
        Integer idContenedor = ruta.getId(); //Obtener id contenedor
        List<Estadia> estadias = estadiaService.findAllByIdContenedor(idContenedor);
        Double costoTotalEstadias = estadias.stream()
                .mapToDouble(Estadia::getCostoTotal)
                .sum();

        Double costoTotalTramos = ruta.getTramos().stream()
                .mapToDouble(Tramo::getCostoReal)
                .sum();
        Double costoTotalViaje = costoTotalEstadias + costoTotalTramos;

        // calcular tiempo final en dias
        Integer tiempoFinalDias = ruta.getTramos().stream()
                .mapToInt(Tramo::getDuracionDias)
                .sum();

        solicitudesService.procesarFinRuta(ruta.getId(), costoTotalViaje, tiempoFinalDias);
        log.info("Fin de viaje procesado para la ruta: {}, costo total: {}, tiempo final dias: {}",
                ruta.getId(), costoTotalViaje, tiempoFinalDias);

    }

}