package com.wtn.agriculture.sample;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {"eureka.client.enabled=false", "spring.cloud.discovery.enabled=false"})
@AutoConfigureMockMvc
class SampleControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void returnsSampleServiceStatus() throws Exception {
        mockMvc.perform(get("/status")).andExpect(status().isOk())
                .andExpect(jsonPath("$.service").value("sample-service"))
                .andExpect(jsonPath("$.message").isNotEmpty());
    }

    @Test
    void publishesOpenApiDocument() throws Exception {
        mockMvc.perform(get("/v3/api-docs")).andExpect(status().isOk())
                .andExpect(jsonPath("$.info.title").value("Agriculture Marketplace Foundation Sample API"));
    }
}
