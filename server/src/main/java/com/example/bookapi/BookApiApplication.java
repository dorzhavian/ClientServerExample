package com.example.bookapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the Book API Server.
 *
 * @SpringBootApplication combines:
 *   - @Configuration        → this class is a source of bean definitions
 *   - @EnableAutoConfiguration → Spring Boot auto-configures Tomcat, Jackson, JPA, etc.
 *   - @ComponentScan        → scans com.example.bookapi and all sub-packages
 *
 * Run: ./mvnw spring-boot:run
 * Server starts on http://localhost:8080
 */
@SpringBootApplication
public class BookApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(BookApiApplication.class, args);
    }
}
