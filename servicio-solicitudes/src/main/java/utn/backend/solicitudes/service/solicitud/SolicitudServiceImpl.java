package utn.backend.solicitudes.service.solicitud;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import utn.backend.solicitudes.dto.request.AsignarRutaDTO;
import utn.backend.solicitudes.dto.request.SolicitudDTO;
import utn.backend.solicitudes.dto.request.finRutaDTO;
import utn.backend.solicitudes.dto.response.RutaResponseDTO;
import utn.backend.solicitudes.dto.response.SolicitudResponseDTO;
import utn.backend.solicitudes.dto.response.external.TarifaDTO;
import utn.backend.solicitudes.entity.Cliente;
import utn.backend.solicitudes.entity.Contenedor;
import utn.backend.solicitudes.entity.Solicitud;
import utn.backend.solicitudes.entity.enums.EstadoSolicitud;
import utn.backend.solicitudes.mapper.SolicitudMapper;
import utn.backend.solicitudes.repository.solicitud.SolicitudRepository;
import utn.backend.solicitudes.service.cliente.ClienteService;
import utn.backend.solicitudes.service.contenedor.ContenedorService;
import utn.backend.solicitudes.service.external.logistica.LogisticaService;
import utn.backend.solicitudes.service.external.tarifas.TarifaService;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class SolicitudServiceImpl implements SolicitudService {

    private final ClienteService clienteService;
    private final ContenedorService contenedorService;
    private final LogisticaService logisticaService;
    private final TarifaService tarifaService;
    private final SolicitudRepository solicitudesRepository;

    @Transactional
    @Override
    public SolicitudResponseDTO crearSolicitud(SolicitudDTO solicitudDTO) {
        // verificar cliente
        Cliente cliente = clienteService.buscarOCrearCliente(solicitudDTO.cliente());

        Contenedor contenedor = contenedorService.crearContenedor(solicitudDTO.contenedor());

        // crear ruta en servicio logistica
        RutaResponseDTO response = logisticaService.crearRuta(
                solicitudDTO.ubicacionOrigen(),
                solicitudDTO.ubicacionDestino()
        );

        Solicitud solicitud = Solicitud.builder()
                .estado(EstadoSolicitud.BORRADOR)
                .costoEstimado(solicitudDTO.costoEstimado())
                .tiempoEstimadoDias(solicitudDTO.tiempoEstimadoDias())
                .cliente(cliente)
                .contenedor(contenedor)
                .ubicacionOrigen(solicitudDTO.ubicacionOrigen().direccion())
                .ubicacionDestino(solicitudDTO.ubicacionDestino().direccion())
                .idRuta(response.id())
                .idTarifa(solicitudDTO.idTarifa())
                .build();

        solicitud = solicitudesRepository.save(solicitud);
        TarifaDTO tarifaDTO = tarifaService.getTarifaById(solicitud.getIdTarifa());
        log.info("Solicitud creada con ID: {}", solicitud.getId());
        return SolicitudMapper.toDto(solicitud, tarifaDTO);
    }

    @Override
    public SolicitudResponseDTO getSolicitudPorId(Integer id) {

        Solicitud solicitud = solicitudesRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Solicitud no encontrada con ID: " + id));

        TarifaDTO tarifaDTO = tarifaService.getTarifaById(solicitud.getIdTarifa());
        return SolicitudMapper.toDto(solicitud, tarifaDTO);
    }

    @Override
    @Transactional
    public SolicitudResponseDTO procesarFinRuta(Integer idRuta, finRutaDTO finRutaDTO) {
        Solicitud solicitud = Optional.ofNullable(solicitudesRepository.findByIdRuta(idRuta))
                .orElseThrow(() -> new EntityNotFoundException("Solicitud no encontrada con ID de ruta: " + idRuta));

        solicitud.setTiempoFinalDias(finRutaDTO.tiempoFinalDias());
        solicitud.setCostoFinal(finRutaDTO.costoTotal());
        solicitud.setEstado(EstadoSolicitud.ENTREGADA);

        solicitud = solicitudesRepository.save(solicitud);
        log.info("Solicitud con ID: {} actualizada con costo final: {} y tiempo final: {}", solicitud.getId(), finRutaDTO.costoTotal(), finRutaDTO.tiempoFinalDias());

        TarifaDTO tarifaDTO = tarifaService.getTarifaById(solicitud.getIdTarifa());
        return SolicitudMapper.toDto(solicitud, tarifaDTO);
    }

    @Override
    public SolicitudResponseDTO getSolicitudByRutaId(Integer idRuta) {
        Solicitud solicitud = Optional.of(solicitudesRepository.findByIdRuta(idRuta))
                .orElseThrow(() -> new EntityNotFoundException("Solicitud no encontrada con ID de ruta: " + idRuta));

        TarifaDTO tarifaDTO = tarifaService.getTarifaById(solicitud.getIdTarifa());
        return SolicitudMapper.toDto(solicitud, tarifaDTO);
    }

    @Override
    @Transactional
    public SolicitudResponseDTO asignarRutaASolicitud(Integer solicitudId, AsignarRutaDTO asignarRutaDTO) {
        Solicitud solicitud = solicitudesRepository.findById(solicitudId)
                .orElseThrow(() -> new EntityNotFoundException("Solicitud no encontrada con ID: " + solicitudId));

        solicitud.setIdRuta(asignarRutaDTO.idRuta());
        solicitud = solicitudesRepository.save(solicitud);
        TarifaDTO tarifaDTO = tarifaService.getTarifaById(solicitud.getIdTarifa());
        log.info("Ruta con ID: {} asignada a la solicitud con ID: {}", asignarRutaDTO.idRuta(), solicitudId);
        return SolicitudMapper.toDto(solicitud, tarifaDTO);
    }
}
