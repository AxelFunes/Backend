package utn.backend.logistica.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
@RequiredArgsConstructor
public class RestClientConfiguration {

    private static final String GOOGLE_MAPS_BASE_URL = "https://maps.googleapis.com/maps/api";
    private final ServicesConfiguration servicesConfiguration;

    @Bean(name = "distanceMatrixRestClient")
    public RestClient distanceMatrixrestClient() {
        return RestClient.builder()
                .baseUrl(GOOGLE_MAPS_BASE_URL)
                .build();
    }

    @Bean(name = "flotaRestClient")
    public RestClient flotaRestClient() {
        return RestClient.builder()
                .baseUrl(servicesConfiguration.getFlotaBaseUrl())
                .build();
    }

    @Bean(name = "tarifasRestClient")
    public RestClient tarifasRestClient() {
        return RestClient.builder()
                .baseUrl(servicesConfiguration.getTarifasBaseUrl())
                .build();
    }

    @Bean(name = "solicitudesRestClient")
    public RestClient solicitudesRestClient() {
        return RestClient.builder()
                .baseUrl(servicesConfiguration.getSolicitudesBaseUrl())
                .build();
    }
}
