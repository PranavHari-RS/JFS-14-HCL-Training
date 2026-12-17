package com.hcl.studentmanagement.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Student Management REST API",
                version = "1.0.0",
                description = "REST API for creating, retrieving, updating and deleting student records.",
                contact = @Contact(name = "HCL JFS Assignment 6")
        )
)
public class OpenApiConfig {
}
