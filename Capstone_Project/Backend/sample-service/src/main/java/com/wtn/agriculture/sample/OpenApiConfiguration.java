package com.wtn.agriculture.sample;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(info = @Info(title = "Agriculture Marketplace Foundation Sample API", version = "v1", description = "Minimal API used to verify the Capstone service foundation"))
public class OpenApiConfiguration { }
