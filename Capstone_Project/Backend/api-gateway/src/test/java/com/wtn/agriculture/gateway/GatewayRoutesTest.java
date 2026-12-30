package com.wtn.agriculture.gateway;

import java.time.Duration;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.gateway.route.Route;
import org.springframework.cloud.gateway.route.RouteLocator;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(properties = {"eureka.client.enabled=false", "spring.cloud.discovery.enabled=false"})
class GatewayRoutesTest {
    @Autowired
    private RouteLocator routeLocator;

    @Test
    void configuresDiscoveredSampleAndAuthServiceRoutes() {
        var routes = routeLocator.getRoutes().collectList().block(Duration.ofSeconds(5));
        assertThat(routes).extracting(Route::getId).contains("sample-service");
        assertThat(routes).filteredOn(route -> route.getId().equals("sample-service"))
                .singleElement().extracting(route -> route.getUri().toString()).isEqualTo("lb://sample-service");
        assertThat(routes).extracting(Route::getId).contains("auth-service", "farmer-service", "product-service", "inventory-service", "order-service", "payment-service", "notification-service");
        assertThat(routes).filteredOn(route -> route.getId().equals("auth-service"))
                .singleElement().extracting(route -> route.getUri().toString()).isEqualTo("lb://auth-service");
        assertThat(routes).filteredOn(route -> route.getId().equals("farmer-service"))
                .singleElement().extracting(route -> route.getUri().toString()).isEqualTo("lb://farmer-service");
        assertThat(routes).filteredOn(route -> route.getId().equals("product-service"))
                .singleElement().extracting(route -> route.getUri().toString()).isEqualTo("lb://product-service");
        for (String service : new String[] {"inventory-service", "order-service", "payment-service", "notification-service"}) {
            assertThat(routes).filteredOn(route -> route.getId().equals(service))
                    .singleElement().extracting(route -> route.getUri().toString()).isEqualTo("lb://" + service);
        }
    }
}
