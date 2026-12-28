package com.wipro.gateway;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayRoutes {
    @Bean
    RouteLocator studentServiceRoutes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("students-route", route -> route.path("/api/students/**")
                        .filters(filters -> filters.stripPrefix(1))
                        .uri("lb://student-service"))
                .route("courses-route", route -> route.path("/api/courses/**")
                        .filters(filters -> filters.stripPrefix(1))
                        .uri("lb://course-service"))
                .route("marks-route", route -> route.path("/api/marks/**")
                        .filters(filters -> filters.stripPrefix(1))
                        .uri("lb://marks-service"))
                .build();
    }
}
