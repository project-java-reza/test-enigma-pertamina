package com.enigma.testpertamina.springboot.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                contact = @Contact(
                        name = "Rizqi Reza Ardiansyah",
                        email = "rizqirezaardiansyah@gmail.com"
                ),
                description = "Swagger documentation for Aplikasi Test Pertamina. All API endpoints use /api/v1 prefix. 🔒 Protected endpoints require login via /auth/login first.",
                title = "Swagger Aplikasi Test Pertamina - API v1",
                version = "1.0.0",
                license = @License(
                        name = "Enigma Camp",
                        url = "https://enigmacamp.com"
                ),
                termsOfService = "Terms of service"
        ),
        servers = {
                @Server(
                        description = "Development",
                        url = "http://localhost:8000"
                )
        }
)
public class SwaggerConfig {

    @Bean
    public GroupedOpenApi publicApi() {
        return GroupedOpenApi.builder()
                .group("public")
                .pathsToMatch("")
                .build();
    }

    @Bean
    public GroupedOpenApi apiV1() {
        return GroupedOpenApi.builder()
                .group("api-v1")
                .pathsToMatch("/api/v1/**", "/auth/**")
                .build();
    }

}
