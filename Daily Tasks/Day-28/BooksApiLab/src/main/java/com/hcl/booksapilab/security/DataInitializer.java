
package com.hcl.booksapilab.security;

import com.hcl.booksapilab.model.Role;
import com.hcl.booksapilab.model.User;
import com.hcl.booksapilab.repository.RoleRepository;
import com.hcl.booksapilab.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initializeUsers(
            UserRepository userRepository,
            RoleRepository roleRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            Role userRole = roleRepository.findByName("USER")
                    .orElseThrow(() ->
                            new IllegalStateException("USER role not found"));

            Role adminRole = roleRepository.findByName("ADMIN")
                    .orElseThrow(() ->
                            new IllegalStateException("ADMIN role not found"));

            // Create normal user
            if (userRepository.findByUsername("testuser").isEmpty()) {

                User user = new User();
                user.setUsername("testuser");
                user.setPassword(
                        passwordEncoder.encode("User@123")
                );
                user.setEnabled(true);
                user.setRoles(Set.of(userRole));

                userRepository.save(user);
            }

            // Create administrator
            if (userRepository.findByUsername("admin").isEmpty()) {

                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(
                        passwordEncoder.encode("Admin@123")
                );
                admin.setEnabled(true);
                admin.setRoles(Set.of(adminRole));

                userRepository.save(admin);
            }
        };
    }
}
