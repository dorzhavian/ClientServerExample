package com.example.bookapi.controller;

import com.example.bookapi.dto.BookDto;
import com.example.bookapi.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

/**
 * REST Controller — exposes the Books API.
 *
 * Base URL: http://localhost:8080/api/v1/books
 *
 * Endpoints:
 *   GET    /api/v1/books              → list all books
 *   GET    /api/v1/books/{id}         → get book by ID
 *   GET    /api/v1/books?author=X     → filter by author
 *   GET    /api/v1/books?genre=X      → filter by genre
 *   GET    /api/v1/books?search=X     → search by title keyword
 *   POST   /api/v1/books              → create new book
 *   PUT    /api/v1/books/{id}         → update existing book
 *   DELETE /api/v1/books/{id}         → delete book
 *
 * Rules demonstrated:
 *   - @RestController = @Controller + @ResponseBody (returns JSON automatically)
 *   - @RequestMapping sets the base path
 *   - Each HTTP verb has its own mapping annotation
 *   - POST returns 201 Created with Location header
 *   - DELETE returns 204 No Content (empty body)
 *   - @Valid triggers Bean Validation on @RequestBody
 */
@RestController
@RequestMapping("/api/v1/books")
@Tag(name = "Books", description = "CRUD operations for books")
public class BookController {

    private final BookService bookService;

    // Constructor injection — testable without Spring context
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // ── GET /api/v1/books ────────────────────────────────────────────────────

    @GetMapping
    @Operation(summary = "List books",
               description = "Returns all books, or filters by author/genre/search keyword")
    public List<BookDto> listBooks(
            @RequestParam(required = false) String author,
            @RequestParam(required = false) String genre,
            @RequestParam(required = false) String search) {

        if (author != null) return bookService.findByAuthor(author);
        if (genre  != null) return bookService.findByGenre(genre);
        if (search != null) return bookService.search(search);
        return bookService.findAll();
    }

    // ── GET /api/v1/books/{id} ───────────────────────────────────────────────

    @GetMapping("/{id}")
    @Operation(summary = "Get book by ID")
    public BookDto getBook(@PathVariable Long id) {
        // Returns 200 OK + BookDto as JSON
        // Throws BookNotFoundException → 404 if not found
        return bookService.findById(id);
    }

    // ── POST /api/v1/books ───────────────────────────────────────────────────

    @PostMapping
    @Operation(summary = "Create a new book")
    public ResponseEntity<BookDto> createBook(
            @RequestBody @Valid BookDto dto,
            UriComponentsBuilder ucb) {

        BookDto saved = bookService.create(dto);

        // Best practice: return 201 Created + Location header pointing to new resource
        URI location = ucb.path("/api/v1/books/{id}")
                          .buildAndExpand(saved.getId())
                          .toUri();

        return ResponseEntity
                .created(location)   // Sets HTTP status 201
                .body(saved);
    }

    // ── PUT /api/v1/books/{id} ───────────────────────────────────────────────

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing book (full replacement)")
    public BookDto updateBook(
            @PathVariable Long id,
            @RequestBody @Valid BookDto dto) {
        // Returns 200 OK with the updated book
        return bookService.update(id, dto);
    }

    // ── DELETE /api/v1/books/{id} ────────────────────────────────────────────

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a book")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        bookService.delete(id);
        // 204 No Content — success but nothing to return
        return ResponseEntity.noContent().build();
    }
}
