package utn.backend.solicitudes.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
@RequiredArgsConstructor
public class RestClientConfiguration {

    private final ServicesConfiguration servicesConfiguration;

    @Bean(name = "logisticaRestClient")
    public RestClient logisticaRestClient() {
        return RestClient.builder()
                .baseUrl(servicesConfiguration.getLogisticaBaseUrl())
                .build();
    }

    @Bean(name = "tarifaRestClient")
    public RestClient tarifaRestClient() {
        return RestClient.builder()
                .baseUrl(servicesConfiguration.getTarifaBaseUrl())
                .build();
    }
}
