package utn.backend.logistica.service.external.solicitudes;

import utn.backend.logistica.dto.response.SolicitudDTO;

public interface SolicitudesService {

    SolicitudDTO getSolicitudById(Integer id);

    SolicitudDTO procesarFinRuta(Integer idRuta, Double costoTotal, Integer tiempoFinalDias);

    SolicitudDTO getSolicitudByRutaId(Integer idRuta);

    SolicitudDTO asignarRutaASolicitud(Integer solicitudId, Integer rutaId);
}
