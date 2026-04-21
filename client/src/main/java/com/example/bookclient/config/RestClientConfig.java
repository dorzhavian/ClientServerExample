package com.example.bookclient.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

/**
 * Configuration class that creates a RestClient bean.
 *
 * Why a @Bean instead of creating RestClient inline?
 *   - The baseUrl is read from application.properties (not hardcoded)
 *   - The bean is shared across all components that inject RestClient
 *   - Easy to add common headers, interceptors, or timeouts in one place
 */
@Configuration
public class RestClientConfig {

    // Reads: book.api.base-url=http://localhost:8080 from application.properties
    @Value("${book.api.base-url}")
    private String baseUrl;

    @Bean
    public RestClient restClient(RestClient.Builder builder) {
        return builder
                .baseUrl(baseUrl)
                // Set default Accept header — we expect JSON from the server
                .defaultHeader("Accept", "application/json")
                // Set default Content-Type — we send JSON to the server
                .defaultHeader("Content-Type", "application/json")
                .build();
    }
}
