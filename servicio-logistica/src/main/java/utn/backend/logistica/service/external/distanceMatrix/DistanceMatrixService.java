package utn.backend.logistica.service.external.distanceMatrix;

import com.github.benmanes.caffeine.cache.Cache;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import utn.backend.logistica.config.GoogleMapsConfigurationProperties;
import utn.backend.logistica.dto.response.external.DistanceMatrixResponseDTO;
import utn.backend.logistica.exception.ExternalServiceException;

@Service
@RequiredArgsConstructor
@Slf4j
public class DistanceMatrixService {

    private static final String DISTANCE_MATRIX_URL = "/distancematrix/json";
    private static final String ORIGINS_PARAM = "origins";
    private static final String DESTINATIONS_PARAM = "destinations";
    private static final String UNITS_PARAM = "units";
    private static final String KEY_PARAM = "key";
    private static final String METRIC_UNITS = "metric";

    private final GoogleMapsConfigurationProperties googleConfig;

    private final RestClient distanceMatrixRestClient;

    private final Cache<String, DistanceMatrixResponseDTO> cacheDistanceMatrix;

    public DistanceMatrixResponseDTO calcularDistancia(String origen, String destino) {

        //check cache
        DistanceMatrixResponseDTO cached = cacheDistanceMatrix.getIfPresent(buildCacheKey(origen, destino));
        if (cached != null) {
            return cached;
        }

        try {
            var result = distanceMatrixRestClient.get()
                    .uri(buildUrl(origen, destino))
                    .retrieve()
                    .toEntity(DistanceMatrixResponseDTO.class);

            //chequear status - TODO: revisar logica
            if (result.getStatusCode().is5xxServerError()) {
                //log error
                log.error("Error al obtener distancia desde Google Maps Distance Matrix API: {} , {}", result.getStatusCode(), result.getBody());
                return null;
            }

            //cache result
            cacheDistanceMatrix.put(buildCacheKey(origen, destino), result.getBody());

            return result.getBody();
        } catch (Exception e) {
            log.info("Error Distance Matrix API: {}", e.getMessage());
            throw new ExternalServiceException("Error al comunicarse con el servicio de Google Maps Distance Matrix API");
        }
    }

    private String buildUrl(String origen, String destino) {
        return DISTANCE_MATRIX_URL + "?" +
                ORIGINS_PARAM + "=" + origen + "&" +
                DESTINATIONS_PARAM + "=" + destino + "&" +
                UNITS_PARAM + "=" + METRIC_UNITS + "&" +
                KEY_PARAM + "=" + googleConfig.getApiKey();
    }

    private String buildCacheKey(String origen, String destino) {
        return origen + "_" + destino;
    }
}
