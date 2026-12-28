package com.wipro.eurekaserver;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import static org.assertj.core.api.Assertions.assertThat;
@SpringBootTest(webEnvironment=SpringBootTest.WebEnvironment.RANDOM_PORT)
class EurekaServerTest {
 @LocalServerPort int port; @Autowired TestRestTemplate rest;
 @Test void servesRegistryDashboard(){var response=rest.getForEntity("http://localhost:"+port+"/",String.class);assertThat(response.getStatusCode().is2xxSuccessful()).isTrue();assertThat(response.getBody()).contains("Eureka");}
}
