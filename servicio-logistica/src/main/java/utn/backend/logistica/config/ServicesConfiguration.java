package utn.backend.logistica.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Setter
@Getter
@Configuration
@ConfigurationProperties(prefix = "services")
public class ServicesConfiguration {

    private String flotaBaseUrl;
    private String tarifasBaseUrl;
    private String solicitudesBaseUrl;

}
