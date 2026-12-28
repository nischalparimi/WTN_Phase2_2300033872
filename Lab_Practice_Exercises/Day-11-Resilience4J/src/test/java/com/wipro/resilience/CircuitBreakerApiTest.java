package com.wipro.resilience;

import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = "eureka.client.enabled=false")
@AutoConfigureMockMvc
class CircuitBreakerApiTest {
    @Autowired MockMvc mvc;
    @Autowired CircuitBreakerRegistry registry;

    @AfterEach
    void resetBreaker() {
        registry.circuitBreaker("courseService").reset();
    }

    @Test
    void returnsFallbackAndOpensAfterFailureThreshold() throws Exception {
        mvc.perform(get("/demo/reset")).andExpect(status().isOk()).andExpect(jsonPath("$.state").value("CLOSED"));
        mvc.perform(get("/demo/courses/1?simulateFailure=true"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.fallback").value(true));
        mvc.perform(get("/demo/courses/1?simulateFailure=true"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.fallback").value(true));
        mvc.perform(get("/demo/state")).andExpect(status().isOk()).andExpect(jsonPath("$.state").value("OPEN"));
        mvc.perform(get("/demo/courses/1"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.fallback").value(true))
                .andExpect(jsonPath("$.message").value("Circuit is OPEN; request was not sent to Course Service"));
    }
}
