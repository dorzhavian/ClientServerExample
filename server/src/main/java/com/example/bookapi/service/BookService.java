package com.example.bookapi.service;

import com.example.bookapi.dto.BookDto;
import com.example.bookapi.exception.BookNotFoundException;
import com.example.bookapi.model.Book;
import com.example.bookapi.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service layer — contains all business logic for books.
 *
 * Rule: Controllers are thin. They only validate input, call the service,
 * and map the result to an HTTP response. All logic lives here.
 *
 * @Transactional ensures that operations involving multiple DB writes
 * are atomic — all succeed or all roll back.
 */
@Service
@Transactional(readOnly = true)     // All methods read-only by default
public class BookService {

    private final BookRepository bookRepository;

    // Constructor injection (preferred over @Autowired on fields)
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // ── Read operations ──────────────────────────────────────────────────────

    public List<BookDto> findAll() {
        return bookRepository.findAll()
                .stream()
                .map(BookDto::from)
                .toList();
    }

    public BookDto findById(Long id) {
        return bookRepository.findById(id)
                .map(BookDto::from)
                .orElseThrow(() -> new BookNotFoundException(id));
    }

    public List<BookDto> findByAuthor(String author) {
        return bookRepository.findByAuthor(author)
                .stream()
                .map(BookDto::from)
                .toList();
    }

    public List<BookDto> findByGenre(String genre) {
        return bookRepository.findByGenre(genre)
                .stream()
                .map(BookDto::from)
                .toList();
    }

    public List<BookDto> search(String keyword) {
        return bookRepository.findByTitleContainingIgnoreCase(keyword)
                .stream()
                .map(BookDto::from)
                .toList();
    }

    // ── Write operations ─────────────────────────────────────────────────────

    @Transactional  // Override class-level readOnly=true
    public BookDto create(BookDto dto) {
        Book book = dto.toEntity();
        Book saved = bookRepository.save(book);
        return BookDto.from(saved);
    }

    @Transactional
    public BookDto update(Long id, BookDto dto) {
        Book existing = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));
        existing.setTitle(dto.getTitle());
        existing.setAuthor(dto.getAuthor());
        existing.setYear(dto.getYear());
        existing.setGenre(dto.getGenre());
        // No explicit save() needed — @Transactional detects dirty entity
        return BookDto.from(existing);
    }

    @Transactional
    public void delete(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new BookNotFoundException(id);
        }
        bookRepository.deleteById(id);
    }
}
