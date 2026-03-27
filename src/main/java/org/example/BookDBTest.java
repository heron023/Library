package org.example;

import org.junit.jupiter.api.*;
import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class BookDBTest {

    private Integer testBookCode;

    @BeforeAll
    void setup() throws SQLException {
        Book book = new Book(null, "Test Book", "Test Author");
        BookDB.insertBook(book);

        List<Book> books = BookDB.getAllBooks();
        testBookCode = books.stream()
                .filter(b -> b.title.equals("Test Book") && b.author.equals("Test Author"))
                .map(b -> b.code)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Test book not found"));
    }

    @Test
    void testInsertBook() throws SQLException {
        Book book = new Book(null, "Another Book", "Another Author");
        BookDB.insertBook(book);

        List<Book> books = BookDB.getAllBooks();
        boolean found = books.stream()
                .anyMatch(b -> b.title.equals("Another Book"));
        assertTrue(found, "Inserted book should exist in DB");
    }

    @Test
    void testUpdateBook() throws SQLException {
        BookDB.updateBook(testBookCode, "Updated Book", "Updated Author");

        List<Book> books = BookDB.getAllBooks();
        boolean found = books.stream()
                .anyMatch(b -> b.code.equals(testBookCode) && b.title.equals("Updated Book"));
        assertTrue(found, "Book should be updated in DB");
    }

    @Test
    void testDeleteBook() throws SQLException {
        BookDB.deleteBook(testBookCode);

        List<Book> books = BookDB.getAllBooks();
        boolean exists = books.stream()
                .anyMatch(b -> b.code.equals(testBookCode));
        assertFalse(exists, "Book should be deleted from DB");
    }
}