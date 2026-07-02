package com.hotel.svc_reservations.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * HTTP client configuration.
 *
 * RestTemplate  — synchronous and blocking; used when a simple request-response
 *                 pattern is sufficient and the thread can afford to block.
 *
 * WebClient     — reactive and non-blocking; more flexible for async scenarios
 *                 and streaming. Used here (with .block()) to demonstrate its API
 *                 alongside RestTemplate per assignment requirements.
 */
@Configuration
public class AppConfig {

    @Value("${rooms.service.url}")
    private String roomsServiceUrl;

    /**
     * RestTemplate is the classic Spring HTTP client.
     * Synchronous: the calling thread blocks until the response arrives.
     */
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    /**
     * WebClient is the modern Spring 5+ reactive HTTP client.
     * Non-blocking by default; here configured with the svc-rooms base URL
     * so client classes can use relative paths like /api/v1/rooms/{id}.
     */
    @Bean
    public WebClient webClient() {
        return WebClient.builder()
                .baseUrl(roomsServiceUrl)
                .build();
    }
}
