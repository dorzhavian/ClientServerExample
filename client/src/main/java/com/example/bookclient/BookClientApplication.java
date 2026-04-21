package com.example.bookclient;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the Book API Client.
 *
 * IMPORTANT: Start the SERVER (book-api-server) on port 8080 FIRST.
 * Then start this client on port 8081.
 *
 * Run: ./mvnw spring-boot:run
 *
 * The DemoRunner will automatically execute all HTTP calls
 * and print the results to the console.
 */
@SpringBootApplication
public class BookClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(BookClientApplication.class, args);
    }
}
