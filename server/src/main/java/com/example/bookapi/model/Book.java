package com.example.bookapi.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * JPA Entity — maps to the "books" table in the H2 database.
 *
 * Lesson note: Never expose the Entity directly through the REST API.
 * Use BookDto instead. This decouples your API contract from your DB schema.
 */
@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String author;

    @Column(nullable = false)
    private int year;

    @Column(nullable = false)
    private String genre;

    @Column(updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    // ── Lifecycle hooks ──────────────────────────────────────────────────────

    @PrePersist
    void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    // ── Constructors ─────────────────────────────────────────────────────────

    public Book() {}

    public Book(String title, String author, int year, String genre) {
        this.title  = title;
        this.author = author;
        this.year   = year;
        this.genre  = genre;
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

    public LocalDateTime getCreatedAt()    { return createdAt; }
    public LocalDateTime getUpdatedAt()    { return updatedAt; }
}
