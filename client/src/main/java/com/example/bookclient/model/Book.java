package com.example.bookclient.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Client-side representation of a Book.
 *
 * @JsonIgnoreProperties(ignoreUnknown = true) means if the server adds
 * new fields later, the client won't crash — it just ignores unknown fields.
 * This is good practice for loose coupling between client and server.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Book {

    private Long   id;
    private String title;
    private String author;
    private int    year;
    private String genre;

    // Required by Jackson for deserialization (JSON → Java object)
    public Book() {}

    public Book(String title, String author, int year, String genre) {
        this.title  = title;
        this.author = author;
        this.year   = year;
        this.genre  = genre;
    }

    // ── Getters & Setters ────────────────────────────────────────────────────

    public Long   getId()                    { return id; }
    public void   setId(Long id)             { this.id = id; }

    public String getTitle()                 { return title; }
    public void   setTitle(String title)     { this.title = title; }

    public String getAuthor()                { return author; }
    public void   setAuthor(String author)   { this.author = author; }

    public int    getYear()                  { return year; }
    public void   setYear(int year)          { this.year = year; }

    public String getGenre()                 { return genre; }
    public void   setGenre(String genre)     { this.genre = genre; }

    @Override
    public String toString() {
        return String.format("Book{id=%d, title='%s', author='%s', year=%d, genre='%s'}",
                             id, title, author, year, genre);
    }
}
