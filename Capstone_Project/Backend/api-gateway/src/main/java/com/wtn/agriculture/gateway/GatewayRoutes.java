package com.wtn.agriculture.gateway;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayRoutes {
    @Bean
    RouteLocator foundationRoutes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("sample-service", route -> route.path("/api/sample/**")
                        .filters(filters -> filters.stripPrefix(2))
                        .uri("lb://sample-service"))
                .route("auth-service", route -> route.path("/api/auth/**")
                        .uri("lb://auth-service"))
                .route("farmer-service", route -> route.path("/api/farmers/**")
                        .uri("lb://farmer-service"))
                .route("product-service", route -> route.path("/api/products/**", "/api/categories/**")
                        .uri("lb://product-service"))
                .route("inventory-service", route -> route.path("/api/inventory/**")
                        .uri("lb://inventory-service"))
                .route("order-service", route -> route.path("/api/cart/**", "/api/orders/**")
                        .uri("lb://order-service"))
                .route("payment-service", route -> route.path("/api/payments/**")
                        .uri("lb://payment-service"))
                .route("notification-service", route -> route.path("/api/notifications/**")
                        .uri("lb://notification-service"))
                .build();
    }
}
