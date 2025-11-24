package utn.backend.solicitudes.service.solicitud;

import utn.backend.solicitudes.dto.request.AsignarRutaDTO;
import utn.backend.solicitudes.dto.request.SolicitudDTO;
import utn.backend.solicitudes.dto.request.finRutaDTO;
import utn.backend.solicitudes.dto.response.SolicitudResponseDTO;

public interface SolicitudService {

    SolicitudResponseDTO crearSolicitud(SolicitudDTO solicitudDto);

    SolicitudResponseDTO getSolicitudPorId(Integer id);

    SolicitudResponseDTO procesarFinRuta(Integer idRuta, finRutaDTO finRutaDTO);

    SolicitudResponseDTO getSolicitudByRutaId(Integer idRuta);

    SolicitudResponseDTO asignarRutaASolicitud(Integer solicitudId, AsignarRutaDTO asignarRutaDTO);
}
