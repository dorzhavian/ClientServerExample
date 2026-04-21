package com.example.bookapi.dto;

import jakarta.validation.constraints.*;

/**
 * Data Transfer Object for the Book REST API.
 *
 * Why DTO instead of Entity?
 *   1. Decouples the API contract from the database schema.
 *   2. Prevents over-posting attacks (client cannot set id, createdAt, etc.).
 *   3. Allows field renaming/shaping without changing the DB.
 *
 * Validation annotations are enforced by @Valid in the controller.
 */
public class BookDto {

    // Returned in responses, ignored on input (set by the server)
    private Long id;

    @NotBlank(message = "Title must not be blank")
    @Size(max = 255, message = "Title must be 255 characters or fewer")
    private String title;

    @NotBlank(message = "Author must not be blank")
    @Size(max = 255, message = "Author must be 255 characters or fewer")
    private String author;

    @Min(value = 1000, message = "Year must be at least 1000")
    @Max(value = 2100, message = "Year must be at most 2100")
    private int year;

    @NotBlank(message = "Genre must not be blank")
    private String genre;

    // ── Constructors ─────────────────────────────────────────────────────────

    public BookDto() {}

    public BookDto(Long id, String title, String author, int year, String genre) {
        this.id     = id;
        this.title  = title;
        this.author = author;
        this.year   = year;
        this.genre  = genre;
    }

    // ── Static factory: Entity → DTO ─────────────────────────────────────────

    public static BookDto from(com.example.bookapi.model.Book book) {
        return new BookDto(
            book.getId(),
            book.getTitle(),
            book.getAuthor(),
            book.getYear(),
            book.getGenre()
        );
    }

    // ── Convert DTO → Entity ─────────────────────────────────────────────────

    public com.example.bookapi.model.Book toEntity() {
        return new com.example.bookapi.model.Book(title, author, year, genre);
    }

    // ── Getters & Setters ────────────────────────────────────────────────────

    public Long getId()                    { return id; }
    public void setId(Long id)             { this.id = id; }

    public String getTitle()               { return title; }
    public void setTitle(String title)     { this.title = title; }

    public String getAuthor()              { return author; }
    public void setAuthor(String author)   { this.author = author; }

    public int getYear()                   { return year; }
    public void setYear(int year)          { this.year = year; }

    public String getGenre()               { return genre; }
    public void setGenre(String genre)     { this.genre = genre; }
}
