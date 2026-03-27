package org.example;

public class SQL {
    public static final String SELECT_Books = "SELECT * FROM Books";
    public static final String INSERT_PREPARED_Books = "INSERT INTO Books (title,author) VALUES (?, ?)";
    public static final String UPDATE_Book = "UPDATE Books SET title = ?, author = ? WHERE code = ?";
    public static final String DROP_Book = "DELETE FROM Books WHERE code = ?";

    public static final String SELECT_Members = "SELECT * FROM Members";
    public static final String INSERT_PREPARED_Member = "INSERT INTO Members (name, email, join_date) VALUES (?, ?, ?)";
    public static final String UPDATE_Member = "UPDATE Members SET name = ?, email = ?, join_date = ? WHERE id = ?";
    public static final String DELETE_Member = "DELETE FROM Members WHERE id = ?";

    public static final String SELECT_BORROWINGS = "SELECT br.book_code, br.member_id, " + "b.title AS title, m.name AS name, " + "br.borrow_date, br.return_date " + "FROM Borrowings br " + "JOIN Books b ON br.book_code = b.code " + "JOIN Members m ON br.member_id = m.id";
    public static final String RETURN_BORROWINGS = "UPDATE Borrowings " + "SET return_date = ? " + "WHERE book_code = ? AND member_id = ? AND borrow_date = ?";
    public static final String INSERT_BORROWINGS = "INSERT INTO Borrowings (book_code, member_id, borrow_date) " + "VALUES (?, ?, ?)";
}
