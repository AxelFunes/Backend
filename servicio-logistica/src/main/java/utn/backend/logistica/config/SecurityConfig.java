//package utn.backend.logistica.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
//import org.springframework.security.web.SecurityFilterChain;
//
//import java.util.Collection;
//import java.util.Collections;
//import java.util.Map;
//import java.util.Optional;
//import java.util.stream.Collectors;
//import java.util.stream.Stream;
//
//@Configuration
//@EnableWebSecurity
//@EnableMethodSecurity
//public class SecurityConfig {
//
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        http
//                .csrf(AbstractHttpConfigurer::disable)
//                .authorizeHttpRequests(auth -> auth
//                        .requestMatchers(
//                                "/v3/api-docs/**",
//                                "/swagger-ui/**"
//                        ).permitAll()
//                        .requestMatchers("/api/logistica/**").hasAnyRole("ADMINISTRADOR", "TRANSPORTISTA", "CLIENTE")
//                        .anyRequest().authenticated()
//                )
//                .oauth2ResourceServer(oauth2 -> oauth2.jwt(jwt -> jwt.jwtAuthenticationConverter(jwtAuthConverter())));
//        return http.build();
//    }
//
//    private JwtAuthenticationConverter jwtAuthConverter() {
//        JwtAuthenticationConverter converter = new JwtAuthenticationConverter();
//
//        converter.setJwtGrantedAuthoritiesConverter(jwt -> {
//            Stream<String> realmRoles = Optional.ofNullable(jwt.getClaimAsMap("realm_access"))
//                    .map(m -> (Collection<String>) m.get("roles"))
//                    .orElse(Collections.emptyList())
//                    .stream();
//
//            Stream<String> clientRoles = Optional.ofNullable(jwt.getClaimAsMap("resource_access"))
//                    .map(m -> (Map<String, Object>) m.get("tp-backend-client"))
//                    .map(c -> (Collection<String>) c.get("roles"))
//                    .orElse(Collections.emptyList())
//                    .stream();
//
//            return Stream.concat(realmRoles, clientRoles)
//                    .map(role -> new SimpleGrantedAuthority("ROLE_" + role))
//                    .collect(Collectors.toSet());
//        });
//
//        return converter;
//    }
//}
package utn.backend.logistica.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.web.BearerTokenAuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    // 🔓 Perfil local: no pide token, deja pasar todo
    @Bean
    @Profile("local")
    public SecurityFilterChain securityFilterChainLocal(HttpSecurity http) throws Exception {
        return http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll()
                )
                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint(new BearerTokenAuthenticationEntryPoint())
                )
                .build();
    }

    // 🔐 Otros perfiles (docker / prod): lo que ya tenías
    @Bean
    @Profile("!local")
    public SecurityFilterChain securityFilterChainProd(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/v3/api-docs/**",
                                "/swagger-ui/**"
                        ).permitAll()
                        .requestMatchers("/api/logistica/**")
                        .hasAnyRole("ADMINISTRADOR", "TRANSPORTISTA", "CLIENTE")
                        .anyRequest().authenticated()
                )
                .oauth2ResourceServer(oauth2 ->
                        oauth2.jwt(jwt -> jwt.jwtAuthenticationConverter(jwtAuthConverter()))
                );

        return http.build();
    }

    private JwtAuthenticationConverter jwtAuthConverter() {
        JwtAuthenticationConverter converter = new JwtAuthenticationConverter();

        converter.setJwtGrantedAuthoritiesConverter(jwt -> {
            Stream<String> realmRoles = Optional.ofNullable(jwt.getClaimAsMap("realm_access"))
                    .map(m -> (Collection<String>) m.get("roles"))
                    .orElse(Collections.emptyList())
                    .stream();

            Stream<String> clientRoles = Optional.ofNullable(jwt.getClaimAsMap("resource_access"))
                    .map(m -> (Map<String, Object>) m.get("tp-backend-client"))
                    .map(c -> (Collection<String>) c.get("roles"))
                    .orElse(Collections.emptyList())
                    .stream();

            return Stream.concat(realmRoles, clientRoles)
                    .map(role -> new SimpleGrantedAuthority("ROLE_" + role))
                    .collect(Collectors.toSet());
        });

        return converter;
    }
}
