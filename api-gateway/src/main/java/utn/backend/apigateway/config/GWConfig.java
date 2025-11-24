package utn.backend.apigateway.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GWConfig {

    @Value("${services.solicitudes-base-url}")
    private String solicitudesBaseUrl;

    @Value("${services.logistica-base-url}")
    private String logisticaBaseUrl;

    @Value("${services.flota-base-url}")
    private String flotaBaseUrl;

    @Value("${services.tarifas-base-url}")
    private String tarifasBaseUrl;

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("solicitudes-service", r -> r
                        .path("/api/solicitudes/**")
                        .uri(solicitudesBaseUrl))
                .route("logistica-service", r -> r
                        .path("/api/logistica/**")
                        .uri(logisticaBaseUrl))
                .route("flota-service", r -> r
                        .path("/api/flota/**")
                        .uri(flotaBaseUrl))
                .route("tarifas-service", r -> r
                        .path("/api/tarifas/**")
                        .uri(tarifasBaseUrl))
                .build();
    }
}
