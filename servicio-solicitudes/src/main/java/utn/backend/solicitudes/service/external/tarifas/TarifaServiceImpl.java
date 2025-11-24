package utn.backend.solicitudes.service.external.tarifas;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import utn.backend.solicitudes.dto.response.external.TarifaDTO;
import utn.backend.solicitudes.exception.ExternalServiceException;

@Service
@RequiredArgsConstructor
@Slf4j
public class TarifaServiceImpl implements TarifaService {

    private final RestClient tarifaRestClient;

    @Override
    public TarifaDTO getTarifaById(Integer idTarifa) {
        if (idTarifa == null) {
            log.warn("El id de la tarifa es nulo");
            throw new ExternalServiceException("El id de la tarifa no puede ser nulo");
        }
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            return tarifaRestClient.get()
                    .uri("/tarifas/{id}", idTarifa)
                    .header("Authorization", "Bearer " + ((Jwt) authentication.getPrincipal()).getTokenValue())
                    .retrieve()
                    .toEntity(TarifaDTO.class)
                    .getBody();
        } catch (Exception e) {
            log.info("Error al comunicarse con el servicio de tarifas: {}", e.getMessage());
            throw new ExternalServiceException("Error al comunicarse con el servicio de tarifas");
        }
    }
}
