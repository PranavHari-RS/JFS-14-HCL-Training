
package com.hcl.booksapilab.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class FlawedMethodSecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
                // 1. Disables CSRF protection
                .csrf(csrf -> csrf.disable())

                // 2. Allows every request without authentication
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll()
                )

                // 3. Enables form login
                .formLogin(form -> form.permitAll())

                // 4. Enables HTTP Basic authentication
                .httpBasic(basic -> {});

        return http.build();
    }
}
