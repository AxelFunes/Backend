package utn.backend.logistica.service.external.flota;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import utn.backend.logistica.dto.response.external.CamionesAptosDTO;
import utn.backend.logistica.exception.ExternalServiceException;

@Service
@RequiredArgsConstructor
@Slf4j
public class FlotaServiceImpl implements FlotaService {

    private final RestClient flotaRestClient;


    @Override
    public CamionesAptosDTO getCamionesAptos(Double peso, Double volumen) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            return flotaRestClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/camiones/aptos")
                            .queryParam("peso", peso)
                            .queryParam("volumen", volumen)
                            .build())
                    .header("Authorization", "Bearer " + ((Jwt) authentication.getPrincipal()).getTokenValue())
                    .retrieve()
                    .toEntity(CamionesAptosDTO.class)
                    .getBody();
        } catch (Exception e) {
            log.info("Error al crear la ruta en el servicio de logística: {}", e.getMessage());
            throw new ExternalServiceException("Error al crear la ruta en el servicio de logística");
        }
    }

    @Override
    public CamionesAptosDTO.CamionResponseDTO getCamionPorId(Integer idCamion) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            return flotaRestClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/camiones/{id}")
                            .build(idCamion))
                    .header("Authorization", "Bearer " + ((Jwt) authentication.getPrincipal()).getTokenValue())
                    .retrieve()
                    .toEntity(CamionesAptosDTO.CamionResponseDTO.class)
                    .getBody();
        } catch (Exception e) {
            log.info("Error al obtener el camión con id {} del servicio de flota: {}", idCamion, e.getMessage());
            throw new ExternalServiceException("Error al obtener el camión del servicio de flota");
        }
    }
}
