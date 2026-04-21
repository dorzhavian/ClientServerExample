package com.example.bookapi.repository;

import com.example.bookapi.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Spring Data JPA repository for Book entities.
 *
 * JpaRepository<Book, Long> provides out-of-the-box:
 *   - findAll()        → SELECT * FROM books
 *   - findById(id)     → SELECT ... WHERE id = ?
 *   - save(entity)     → INSERT or UPDATE
 *   - deleteById(id)   → DELETE WHERE id = ?
 *   - count()          → SELECT COUNT(*)
 *
 * No implementation needed — Spring generates it automatically at runtime.
 */
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    // Spring Data derives the query from the method name:
    // SELECT * FROM books WHERE author = ?
    List<Book> findByAuthor(String author);

    // SELECT * FROM books WHERE genre = ?
    List<Book> findByGenre(String genre);

    // SELECT * FROM books WHERE title LIKE %keyword%
    List<Book> findByTitleContainingIgnoreCase(String keyword);
}
