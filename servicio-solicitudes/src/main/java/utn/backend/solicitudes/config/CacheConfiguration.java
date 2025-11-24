package utn.backend.solicitudes.config;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import utn.backend.solicitudes.dto.response.UbicacionResponseDTO;

import java.time.Duration;

@Configuration
public class CacheConfiguration {

    @Bean
    public Cache<Integer, UbicacionResponseDTO> cacheUbicaciones() {
        return Caffeine.newBuilder()
                .expireAfterWrite(Duration.ofMinutes(10))
                .maximumSize(1000)
                .build();
    }
}