package utn.backend.logistica.service.external.solicitudes;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import utn.backend.logistica.dto.request.external.AsignarRutaDTO;
import utn.backend.logistica.dto.request.external.finRutaDTO;
import utn.backend.logistica.dto.response.SolicitudDTO;
import utn.backend.logistica.exception.ExternalServiceException;

@Service
@RequiredArgsConstructor
@Slf4j
public class SolicitudesServiceImpl implements SolicitudesService {

    private final RestClient solicitudesRestClient;

    @Override
    public SolicitudDTO getSolicitudById(Integer id) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            return solicitudesRestClient.get()
                    .uri("/solicitudes/{id}", id)
                    .header("Authorization", "Bearer " + ((Jwt) authentication.getPrincipal()).getTokenValue())
                    .retrieve()
                    .toEntity(SolicitudDTO.class)
                    .getBody();
        } catch (Exception e) {
            log.info("Error al comunicarse con el servicio de solicitudes: {}", e.getMessage());
            throw new ExternalServiceException("Error al comunicarse con el servicio de solicitudes");
        }
    }

    @Override
    public SolicitudDTO procesarFinRuta(Integer idRuta, Double costoTotal, Integer tiempoFinalDias) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            return solicitudesRestClient.patch()
                    .uri("/solicitudes/ruta/{id}/finalizar", idRuta)
                    .body(finRutaDTO.builder()
                            .costoTotal(costoTotal)
                            .tiempoFinalDias(tiempoFinalDias > 0 ? tiempoFinalDias : 1)
                            .build())
                    .header("Authorization", "Bearer " + ((Jwt) authentication.getPrincipal()).getTokenValue())
                    .retrieve()
                    .toEntity(SolicitudDTO.class)
                    .getBody();
        } catch (Exception e) {
            log.info("Error al actualizar el costo total en el servicio de solicitudes: {}", e.getMessage());
            throw new ExternalServiceException("Error al actualizar el costo total en el servicio de solicitudes");
        }
    }

    @Override
    public SolicitudDTO getSolicitudByRutaId(Integer idRuta) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            return solicitudesRestClient.get()
                    .uri("/solicitudes/ruta/{id}", idRuta)
                    .header("Authorization", "Bearer " + ((Jwt) authentication.getPrincipal()).getTokenValue())
                    .retrieve()
                    .toEntity(SolicitudDTO.class)
                    .getBody();
        } catch (Exception e) {
            log.info("Error al obtener la solicitud por ruta en el servicio de solicitudes: {}", e.getMessage());
            throw new ExternalServiceException("Error al obtener la solicitud por ruta en el servicio de solicitudes");
        }
    }

    @Override
    public SolicitudDTO asignarRutaASolicitud(Integer solicitudId, Integer rutaId) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            return solicitudesRestClient.patch()
                    .uri("/solicitudes/{solicitudId}/ruta", solicitudId)
                    .body(AsignarRutaDTO.builder()
                            .idRuta(rutaId)
                            .build())
                    .header("Authorization", "Bearer " + ((Jwt) authentication.getPrincipal()).getTokenValue())
                    .retrieve()
                    .toEntity(SolicitudDTO.class)
                    .getBody();
        } catch (Exception e) {
            log.info("Error al asignar la ruta a la solicitud en el servicio de solicitudes: {}", e.getMessage());
            throw new ExternalServiceException("Error al asignar la ruta a la solicitud en el servicio de solicitudes");
        }
    }
}
