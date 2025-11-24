package utn.backend.logistica.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * Propiedades relacionadas con la generación de rutas tentativas.
 * Se enlazan desde el prefijo 'rutas' en application-*.yml.
 */
@Configuration
@ConfigurationProperties(prefix = "rutas")
@Getter
@Setter
public class RutasProperties {

    /**
     * Factor máximo de desvío en tiempo respecto a la ruta directa (A->Z).
     */
    private double maxDetourFactor = 8.0;

    /**
     * Desvío lateral máximo (km) que se considera razonable para pasar por un depósito fuera de la línea A->Z
     */
    private double maxLateralDetourKm = 20.0;

    /**
     * Máximo número de depósitos a incluir en una ruta tentativa (por defecto 2 para evitar combinatoria explosiva)
     */
    private int maxDepositosPorRuta = 2;


}
