package com.example.bookapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

/**
 * Thrown when a book with the given ID does not exist.
 *
 * Extending ResponseStatusException causes Spring MVC to automatically
 * return HTTP 404 Not Found without any additional @ExceptionHandler needed.
 */
public class BookNotFoundException extends ResponseStatusException {

    public BookNotFoundException(Long id) {
        super(HttpStatus.NOT_FOUND, "Book not found with id: " + id);
    }
}
