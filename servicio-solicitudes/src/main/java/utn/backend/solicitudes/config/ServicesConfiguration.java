package utn.backend.solicitudes.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Setter
@Getter
@Configuration
@ConfigurationProperties(prefix = "services")
public class ServicesConfiguration {

    private String logisticaBaseUrl;
    private String tarifaBaseUrl;

}
