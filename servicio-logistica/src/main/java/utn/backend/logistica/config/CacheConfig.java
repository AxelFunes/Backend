package utn.backend.logistica.config;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import utn.backend.logistica.dto.response.RutasTentativasDTO;
import utn.backend.logistica.dto.response.external.DistanceMatrixResponseDTO;

import java.time.Duration;

@Configuration
public class CacheConfig {


    @Bean
    public Cache<String, DistanceMatrixResponseDTO> cacheDistanceMatrix() {
        return Caffeine.newBuilder()
                .expireAfterWrite(Duration.ofMinutes(60))
                .maximumSize(1000)
                .build();
    }

    @Bean
    public Cache<Integer, RutasTentativasDTO> cacheRutasTentativas() {
        return Caffeine.newBuilder()
                .expireAfterWrite(Duration.ofMinutes(60))
                .maximumSize(1000)
                .build();
    }
}
