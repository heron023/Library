package org.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDB {
    public static void insertBook(Book book) throws SQLException {
        try (Connection conn = DBConnection.getInstance().getConnection(); PreparedStatement ps = conn.prepareStatement(SQL.INSERT_PREPARED_Books)) {
            ps.setString(1, book.title);
            ps.setString(2, book.author);
            ps.executeUpdate();
        }
    }
    public static void updateBook(Integer code, String title,String author) throws SQLException {
        Connection conn = DBConnection.getInstance().getConnection();
        try (PreparedStatement ps = conn.prepareStatement(SQL.UPDATE_Book)) {
            ps.setString(1,title);
            ps.setString(2,author);
            ps.setInt(3,code);
            ps.executeUpdate();
        }
    }
    public static List<Book> getAllBooks() throws SQLException {
        List<Book> books = new ArrayList<>();
        Connection conn = DBConnection.getInstance().getConnection();

        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(SQL.SELECT_Books)) {

            while (rs.next()) {
                books.add(new Book(
                        rs.getInt("code"),
                        rs.getString("title"),
                        rs.getString("author")
                ));
            }
        }
        return books;
    }

    public static void deleteBook(int code) throws SQLException {
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL.DROP_Book)) {

            ps.setInt(1, code);
            ps.executeUpdate();
        }
    }


}
