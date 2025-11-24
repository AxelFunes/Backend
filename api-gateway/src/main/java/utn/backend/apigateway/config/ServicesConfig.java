package utn.backend.apigateway.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Setter
@Getter
@Configuration
@ConfigurationProperties(prefix = "services")
public class ServicesConfig {

    private String flotaBaseUrl;
    private String tarifasBaseUrl;
   private String solicitudesBaseUrl;
    private String logisticaBaseUrl;
}
