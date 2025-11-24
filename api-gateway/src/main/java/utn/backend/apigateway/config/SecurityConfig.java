//package utn.backend.apigateway.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
//import org.springframework.security.config.web.server.ServerHttpSecurity;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
//import org.springframework.security.oauth2.server.resource.authentication.ReactiveJwtAuthenticationConverterAdapter;
//import org.springframework.security.web.server.SecurityWebFilterChain;
//
//import java.util.Collection;
//import java.util.Collections;
//import java.util.Map;
//import java.util.Optional;
//import java.util.stream.Collectors;
//import java.util.stream.Stream;
//
//
//@Configuration
//@EnableWebFluxSecurity
//public class SecurityConfig {
//
//    @Bean
//    public SecurityWebFilterChain springSecurityFilterChain(ServerHttpSecurity http) {
//        http
//                .csrf(ServerHttpSecurity.CsrfSpec::disable)
//                .authorizeExchange(exchange -> exchange
//                        .pathMatchers("/actuator/health", "/actuator/info").permitAll()
//                        .pathMatchers("/v3/api-docs/**", "/swagger-ui/**").permitAll()
//                        .pathMatchers("/api/flota/**").hasAnyRole("ADMINISTRADOR")
//                        .pathMatchers("/api/solicitudes/**").hasAnyRole("ADMINISTRADOR", "CLIENTE")
//                        .pathMatchers("/api/logistica/**").hasAnyRole("ADMINISTRADOR", "TRANSPORTISTA", "CLIENTE")
//                        .pathMatchers("/api/tarifas/**").hasAnyRole("ADMINISTRADOR")
//                        .anyExchange().authenticated()
//                )
//                .oauth2ResourceServer(oauth2 -> oauth2.jwt(jwt -> jwt.jwtAuthenticationConverter(grantedAuthoritiesExtractor())));
//        return http.build();
//    }
//
//    private ReactiveJwtAuthenticationConverterAdapter grantedAuthoritiesExtractor() {
//        JwtAuthenticationConverter converter = new JwtAuthenticationConverter();
//        converter.setJwtGrantedAuthoritiesConverter(jwt -> {
//            // Roles de realm_access
//            Stream<String> realmRoles = Optional.ofNullable(jwt.getClaimAsMap("realm_access"))
//                    .map(m -> (Collection<String>) m.get("roles"))
//                    .orElse(Collections.emptyList())
//                    .stream();
//
//            // Roles de resource_access (del cliente)
//            Stream<String> clientRoles = Optional.ofNullable(jwt.getClaimAsMap("resource_access"))
//                    .map(m -> (Map<String, Object>) m.get("tp-backend-client"))
//                    .map(c -> (Collection<String>) c.get("roles"))
//                    .orElse(Collections.emptyList())
//                    .stream();
//
//            // Agregamos el prefijo ROLE_
//            return Stream.concat(realmRoles, clientRoles)
//                    .map(role -> new SimpleGrantedAuthority("ROLE_" + role))
//                    .collect(Collectors.toSet());
//        });
//        return new ReactiveJwtAuthenticationConverterAdapter(converter);
//    }
//}
package utn.backend.apigateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    @Bean
    public SecurityWebFilterChain springSecurityFilterChain(ServerHttpSecurity http) {
        return http
                .csrf(ServerHttpSecurity.CsrfSpec::disable)
                .authorizeExchange(exchanges -> exchanges
                        .anyExchange().permitAll()   // TODO: solo así en local
                )
                .build();
    }
}