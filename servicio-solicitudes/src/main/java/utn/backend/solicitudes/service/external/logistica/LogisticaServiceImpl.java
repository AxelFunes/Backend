package utn.backend.solicitudes.service.external.logistica;

import com.github.benmanes.caffeine.cache.Cache;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import utn.backend.solicitudes.dto.request.RutaDTO;
import utn.backend.solicitudes.dto.request.UbicacionRequestDTO;
import utn.backend.solicitudes.dto.response.RutaResponseDTO;
import utn.backend.solicitudes.dto.response.UbicacionResponseDTO;
import utn.backend.solicitudes.exception.ExternalServiceException;

@Service
@RequiredArgsConstructor
@Slf4j
public class LogisticaServiceImpl implements LogisticaService {

    private final RestClient logisticaRestClient;
    private final Cache<Integer, UbicacionResponseDTO> cacheUbicaciones;

    @Override
    public RutaResponseDTO crearRuta(UbicacionRequestDTO ubicacionOrigen,
                                     UbicacionRequestDTO ubicacionDestino) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            return logisticaRestClient.post()
                    .uri("/rutas")
                    .body(RutaDTO.builder()
                            .ubicacionOrigen(ubicacionOrigen)
                            .ubicacionDestino(ubicacionDestino)
                            .build())
                    .header("Authorization", "Bearer " + ((Jwt) authentication.getPrincipal()).getTokenValue())
                    .retrieve()
                    .toEntity(RutaResponseDTO.class)
                    .getBody();
        } catch (Exception e) {
            log.error("Error al crear la ruta en el servicio de logística: {}", e.getMessage());
            throw new ExternalServiceException("Error al crear la ruta en el servicio de logística");
        }
    }

    @Override
    public UbicacionResponseDTO obtenerUbicacion(Integer idUbicacion) {
        UbicacionResponseDTO ubicacion = cacheUbicaciones.getIfPresent(idUbicacion);
        if (ubicacion != null) {
            return ubicacion;
        }

        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            ubicacion = logisticaRestClient.get()
                    .uri("/ubicaciones/{id}", idUbicacion)
                    .header("Authorization", "Bearer " + ((Jwt) authentication.getPrincipal()).getTokenValue())
                    .retrieve()
                    .toEntity(UbicacionResponseDTO.class)
                    .getBody();

            // Almacenar en caché la ubicación obtenida
            cacheUbicaciones.put(idUbicacion, ubicacion);

            return ubicacion;
        } catch (Exception e) {
            log.error("Error al obtener la ubicación en el servicio de logística: {}", e.getMessage());
            throw new ExternalServiceException("Error al obtener la ubicación en el servicio de logística");
        }
    }
}
