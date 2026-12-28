package com.wipro.openapi.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfiguration {
    @Bean
    public OpenAPI studentManagementOpenApi() {
        return new OpenAPI().info(new Info()
                .title("Student Management API")
                .version("1.0.0")
                .description("OpenAPI documentation for the Wipro TalentNext student CRUD exercise.")
                .contact(new Contact().name("Wipro TalentNext Lab")));
    }
}
