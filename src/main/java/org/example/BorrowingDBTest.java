package org.example;

import org.junit.jupiter.api.*;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class BorrowingDBTest {

    private Integer testBookCode;
    private Integer testMemberId;
    @BeforeAll
    void setup() throws SQLException {
        Member member = new Member(null, "Borrow User", "borrowuser@example.com", LocalDate.now());
        MemberDB.insertMember(member);
        List<Member> members = MemberDB.getAllMembers();
        testMemberId = members.stream()
                .filter(m -> m.email.equals("borrowuser@example.com"))
                .map(m -> m.id)
                .findFirst()
                .orElseThrow();

        Book book = new Book(null, "Borrow Book", "Borrow Author");
        BookDB.insertBook(book);
        List<Book> books = BookDB.getAllBooks();
        testBookCode = books.stream()
                .filter(b -> b.title.equals("Borrow Book"))
                .map(b -> b.code)
                .findFirst()
                .orElseThrow();
    }

    @Test
    void testInsertBorrowing() throws SQLException {
        BorrowingDB.insertBorrowing(testBookCode, testMemberId);

        List<Borrowing> borrowings = BorrowingDB.getAllBorrowings();
        boolean found = borrowings.stream()
                .anyMatch(br -> br.bookCode.equals(testBookCode) && br.memberId.equals(testMemberId));
        assertTrue(found, "Borrowing should exist in DB");
    }

    @Test
    void testReturnBorrowing() throws SQLException {
        BorrowingDB.returnBorrowing(testBookCode, testMemberId);
        List<Borrowing> borrowings = BorrowingDB.getAllBorrowings();
        boolean returned = borrowings.stream()
                .anyMatch(br -> br.bookCode.equals(testBookCode) && br.memberId.equals(testMemberId)
                        && br.returnDate != null);
        assertTrue(returned, "Borrowing should be marked as returned");
    }
}