package com.wipro.gateway;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.gateway.route.RouteLocator;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(properties = "eureka.client.enabled=false")
class ApiGatewayRoutesTest {
    @Autowired RouteLocator routes;

    @Test
    void definesDiscoveryBasedRoutesForAllServices() {
        var routeIds = routes.getRoutes().map(route -> route.getId()).collectList().block();
        assertThat(routeIds).contains("students-route", "courses-route", "marks-route");
    }
}
