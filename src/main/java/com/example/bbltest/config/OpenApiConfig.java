package com.example.bbltest.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI userApiOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("User API Application")
                        .version("1.0.0")
                        .description("REST API for managing user data with in-memory storage."));
    }
}
