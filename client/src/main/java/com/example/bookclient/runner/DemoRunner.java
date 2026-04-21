package com.example.bookclient.runner;

import com.example.bookclient.client.BookClient;
import com.example.bookclient.model.Book;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * DemoRunner — demonstrates the full Client/Server flow.
 *
 * When the client application starts, this runner:
 *   1. GETs all books from the server
 *   2. GETs a single book by ID
 *   3. Searches by keyword
 *   4. POSTs a new book
 *   5. PUTs (updates) the new book
 *   6. DELETEs the new book
 *
 * Make sure the SERVER is running on port 8080 before starting the client!
 */
@Component
public class DemoRunner implements CommandLineRunner {

    private final BookClient bookClient;

    public DemoRunner(BookClient bookClient) {
        this.bookClient = bookClient;
    }

    @Override
    public void run(String... args) {
        System.out.println("\n========================================");
        System.out.println("  BOOK API CLIENT — DEMO");
        System.out.println("  (make sure server runs on :8080 first)");
        System.out.println("========================================\n");

        // ── Step 1: GET all books ─────────────────────────────────────────
        System.out.println("📚 [GET] Fetching all books...");
        List<Book> books = bookClient.getAllBooks();
        books.forEach(b -> System.out.println("  → " + b));

        // ── Step 2: GET by ID ─────────────────────────────────────────────
        System.out.println("\n🔍 [GET] Fetching book with ID=1...");
        Optional<Book> book1 = bookClient.getBookById(1L);
        book1.ifPresentOrElse(
            b -> System.out.println("  → Found: " + b),
            () -> System.out.println("  → Not found (404)")
        );

        // ── Step 3: Search ────────────────────────────────────────────────
        System.out.println("\n🔎 [GET] Searching for books with 'Code' in title...");
        List<Book> results = bookClient.searchBooks("Code");
        results.forEach(b -> System.out.println("  → " + b));

        // ── Step 4: POST (create) ─────────────────────────────────────────
        System.out.println("\n➕ [POST] Creating a new book...");
        Book newBook = new Book(
            "Domain-Driven Design",
            "Eric Evans",
            2003,
            "Architecture"
        );
        Book created = bookClient.createBook(newBook);
        System.out.println("  → Created: " + created);
        Long newId = created.getId();

        // ── Step 5: PUT (update) ──────────────────────────────────────────
        System.out.println("\n✏️  [PUT] Updating the new book (id=" + newId + ")...");
        created.setTitle("Domain-Driven Design (2nd Ed.)");
        Book updated = bookClient.updateBook(newId, created);
        System.out.println("  → Updated: " + updated);

        // ── Step 6: DELETE ────────────────────────────────────────────────
        System.out.println("\n🗑️  [DELETE] Deleting book id=" + newId + "...");
        bookClient.deleteBook(newId);
        System.out.println("  → Deleted (server returned 204 No Content)");

        // ── Step 7: Verify 404 ────────────────────────────────────────────
        System.out.println("\n❓ [GET] Trying to fetch deleted book (expect 404)...");
        Optional<Book> gone = bookClient.getBookById(newId);
        gone.ifPresentOrElse(
            b -> System.out.println("  → Still exists? " + b),
            () -> System.out.println("  → Confirmed 404 — book was deleted ✅")
        );

        System.out.println("\n========================================");
        System.out.println("  DEMO COMPLETE");
        System.out.println("========================================\n");
    }
}
