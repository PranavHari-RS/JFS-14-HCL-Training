
package com.hcl.booksapilab.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.http.SessionCreationPolicy;

@Configuration
public class FlawedSecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
                // 1. Disable CSRF completely
                .csrf(csrf -> csrf.disable())

                // 2. Allow requests from every origin
                .cors(cors -> cors.configurationSource(request -> {
                    var config =
                            new org.springframework.web.cors.CorsConfiguration();

                    config.setAllowedOrigins(
                            java.util.List.of("*"));

                    config.setAllowedMethods(
                            java.util.List.of("*"));

                    config.setAllowedHeaders(
                            java.util.List.of("*"));

                    config.setAllowCredentials(true);

                    return config;
                }))

                // 3. Allow every endpoint without authentication
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll()
                )

                // 4. Enable form login
                .formLogin(form -> form.permitAll())

                // 5. Enable HTTP Basic authentication
                .httpBasic(basic -> { })

                // 6. Use session-based authentication
                .sessionManagement(session -> session
                        .sessionCreationPolicy(
                                SessionCreationPolicy.IF_REQUIRED)
                )

                // 7. Disable browser frame protection
                .headers(headers -> headers
                        .frameOptions(frame -> frame.disable())
                );

        return http.build();
    }
}
