package com.wtn.agriculture.discovery;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {"eureka.client.register-with-eureka=false", "eureka.client.fetch-registry=false"})
class DiscoveryServerApplicationTest {
    @Test
    void startsEurekaServerApplicationContext() {
        // Context startup verifies the Eureka server and management configuration.
    }
}
