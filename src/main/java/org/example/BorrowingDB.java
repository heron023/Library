package org.example;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BorrowingDB {

    public static List<Borrowing> getAllBorrowings() throws SQLException {
        List<Borrowing> borrowings = new ArrayList<>();
        try (Connection conn = DBConnection.getInstance().getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(SQL.SELECT_BORROWINGS)) {

            while (rs.next()) {
                Borrowing br = new Borrowing(
                        rs.getInt("book_code"),
                        rs.getInt("member_id"),
                        rs.getDate("borrow_date").toLocalDate(),
                        rs.getDate("return_date") != null ? rs.getDate("return_date").toLocalDate() : null
                );
                borrowings.add(br);
            }
        }
        return borrowings;
    }

    public static void insertBorrowing(int bookCode, int memberId) throws SQLException {
        LocalDate now = LocalDate.now();

        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement check = conn.prepareStatement(
                     "SELECT * FROM Borrowings WHERE book_code = ? AND return_date IS NULL")) {
            check.setInt(1, bookCode);
            ResultSet rs = check.executeQuery();
            if (rs.next()) {
                throw new SQLException("This book has not been returned yet");
            }
        }

        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL.INSERT_BORROWINGS)) {
            ps.setInt(1, bookCode);
            ps.setInt(2, memberId);
            ps.setDate(3, Date.valueOf(now));
            ps.executeUpdate();
        }
    }

    public static void returnBorrowing(int bookCode, int memberId) throws SQLException {
        LocalDate now = LocalDate.now();
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL.RETURN_BORROWINGS)) {
            ps.setDate(1, Date.valueOf(now));
            ps.setInt(2, bookCode);
            ps.setInt(3, memberId);
            ps.setDate(4, Date.valueOf(now));
            int updated = ps.executeUpdate();
            if (updated == 0) {
                throw new SQLException("No borrowing found to return for this book and member");
            }
        }
    }
}

