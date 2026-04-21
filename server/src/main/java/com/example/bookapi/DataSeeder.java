package com.example.bookapi;

import com.example.bookapi.model.Book;
import com.example.bookapi.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Seeds the H2 database with sample books when the server starts.
 *
 * CommandLineRunner runs after the Spring context is fully initialized.
 * Good for loading demo data — remove this class in production!
 */
@Component
public class DataSeeder implements CommandLineRunner {

    private final BookRepository bookRepository;

    public DataSeeder(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public void run(String... args) {
        bookRepository.saveAll(java.util.List.of(
            new Book("Clean Code",                    "Robert C. Martin",   2008, "Software Engineering"),
            new Book("The Pragmatic Programmer",      "Andrew Hunt",        1999, "Software Engineering"),
            new Book("Designing Data-Intensive Apps", "Martin Kleppmann",   2017, "Architecture"),
            new Book("Patterns of Enterprise App",    "Martin Fowler",      2002, "Architecture"),
            new Book("Spring in Action",              "Craig Walls",        2022, "Java/Spring"),
            new Book("Java Concurrency in Practice",  "Brian Goetz",        2006, "Java/Spring")
        ));
        System.out.println("✅  Sample data loaded: 6 books in the database.");
        System.out.println("📚  API ready at: http://localhost:8080/api/v1/books");
        System.out.println("🔍  Swagger UI:   http://localhost:8080/swagger-ui.html");
        System.out.println("🛢️   H2 Console:   http://localhost:8080/h2-console");
    }
}
