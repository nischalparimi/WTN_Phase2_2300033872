package com.wipro.resilience;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.web.client.RestClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
class CourseClientConfiguration {
    @Bean
    @LoadBalanced
    RestClient.Builder loadBalancedRestClientBuilder() {
        return RestClient.builder();
    }

    @Bean
    CourseClient courseClient(RestClient.Builder loadBalancedRestClientBuilder) {
        return new CourseClient(loadBalancedRestClientBuilder);
    }
}

class CourseClient {
    private final RestClient restClient;

    CourseClient(RestClient.Builder builder) {
        this.restClient = builder.build();
    }

    CourseResponse getCourse(long id) {
        return restClient.get()
                .uri("http://course-service/courses/{id}", id)
                .retrieve()
                .body(CourseResponse.class);
    }
}
