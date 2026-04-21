package com.example.bookclient.client;

import com.example.bookclient.model.Book;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Optional;

/**
 * HTTP Client for the Books REST API.
 *
 * This is the "Client" side of the Client/Server architecture.
 * It uses Spring's RestClient (introduced in Spring 6.1) to call
 * the server running on localhost:8080.
 *
 * RestClient fluent API pattern:
 *   restClient
 *     .get() / .post() / .put() / .delete()
 *     .uri(...)
 *     .body(...)    [for POST/PUT only]
 *     .retrieve()
 *     .body(T.class) or .toEntity(T.class)
 */
@Component
public class BookClient {

    private final RestClient restClient;

    // RestClient bean is injected from RestClientConfig
    public BookClient(RestClient restClient) {
        this.restClient = restClient;
    }

    // ── GET /api/v1/books ────────────────────────────────────────────────────

    /**
     * Fetches all books from the server.
     * ParameterizedTypeReference is needed because Java erases generic types at
     * runtime — List<Book>.class doesn't exist, so we use this wrapper instead.
     */
    public List<Book> getAllBooks() {
        return restClient
                .get()
                .uri("/api/v1/books")
                .retrieve()
                .body(new ParameterizedTypeReference<List<Book>>() {});
    }

    // ── GET /api/v1/books/{id} ───────────────────────────────────────────────

    /**
     * Fetches a single book by ID.
     * Returns Optional.empty() if the server returns 404.
     */
    public Optional<Book> getBookById(Long id) {
        try {
            Book book = restClient
                    .get()
                    .uri("/api/v1/books/{id}", id)
                    .retrieve()
                    .body(Book.class);
            return Optional.ofNullable(book);
        } catch (HttpClientErrorException.NotFound e) {
            // Server returned 404 → book doesn't exist
            return Optional.empty();
        }
    }

    // ── GET /api/v1/books?author=X ───────────────────────────────────────────

    public List<Book> getBooksByAuthor(String author) {
        return restClient
                .get()
                .uri("/api/v1/books?author={author}", author)
                .retrieve()
                .body(new ParameterizedTypeReference<List<Book>>() {});
    }

    // ── GET /api/v1/books?search=X ───────────────────────────────────────────

    public List<Book> searchBooks(String keyword) {
        return restClient
                .get()
                .uri("/api/v1/books?search={keyword}", keyword)
                .retrieve()
                .body(new ParameterizedTypeReference<List<Book>>() {});
    }

    // ── POST /api/v1/books ───────────────────────────────────────────────────

    /**
     * Creates a new book on the server.
     * Returns the created Book (with its server-assigned ID).
     * The server responds with HTTP 201 Created + Location header.
     */
    public Book createBook(Book book) {
        ResponseEntity<Book> response = restClient
                .post()
                .uri("/api/v1/books")
                .body(book)             // Serialized to JSON automatically
                .retrieve()
                .toEntity(Book.class);

        System.out.println("  Server responded with: " + response.getStatusCode());
        System.out.println("  Location: " + response.getHeaders().getLocation());
        return response.getBody();
    }

    // ── PUT /api/v1/books/{id} ───────────────────────────────────────────────

    /**
     * Fully replaces a book on the server.
     */
    public Book updateBook(Long id, Book book) {
        return restClient
                .put()
                .uri("/api/v1/books/{id}", id)
                .body(book)
                .retrieve()
                .body(Book.class);
    }

    // ── DELETE /api/v1/books/{id} ────────────────────────────────────────────

    /**
     * Deletes a book. Server returns 204 No Content on success.
     */
    public void deleteBook(Long id) {
        restClient
                .delete()
                .uri("/api/v1/books/{id}", id)
                .retrieve()
                .toBodilessEntity();    // 204 has no body — use toBodilessEntity()
    }
}
