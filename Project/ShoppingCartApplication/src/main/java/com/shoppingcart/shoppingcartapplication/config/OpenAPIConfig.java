
package com.shoppingcart.shoppingcartapplication.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Shopping Cart Management System API",
                version = "1.0",
                description = "REST API for Product Management, Cart Management and Checkout"
        )
)
public class OpenAPIConfig {
}
