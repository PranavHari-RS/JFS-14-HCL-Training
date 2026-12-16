
package com.pgcrp.publicgrievancecomplaintredressalportal.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Public Grievance Complaint Redressal Portal API")
                        .description(
                                "REST API documentation for the Public Grievance " +
                                        "Complaint Redressal Portal (PGCRP). " +
                                        "This API allows citizens to file complaints, " +
                                        "track complaints, update complaint details, " +
                                        "manage complaint status and submit feedback."
                        )
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("PGCRP Development Team")
                                .email("pgcrp@example.com")
                        )
                );
    }
}
