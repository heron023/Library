package org.example;


import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class BorrowingServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Borrowings</h2>");

        try {
            List<Borrowing> borrowings = BorrowingDB.getAllBorrowings();

            out.println("<table border='1'>");
            out.println("<tr><th>Book Code</th><th>Member ID</th><th>Borrow Date</th><th>Return Date</th><th>Actions</th></tr>");

            for (Borrowing b : borrowings) {
                out.println("<tr>");
                out.println("<td>" + b.bookCode + "</td>");
                out.println("<td>" + b.memberId + "</td>");
                out.println("<td>" + b.borrowDate + "</td>");
                out.println("<td>" + (b.returnDate != null ? b.returnDate : "") + "</td>");
                out.println("<td>");

                if (b.returnDate == null) {
                    out.println("<form method='post' action='/borrowings' style='display:inline;'>");
                    out.println("<input type='hidden' name='action' value='return'>");
                    out.println("<input type='hidden' name='bookCode' value='" + b.bookCode + "'>");
                    out.println("<input type='hidden' name='memberId' value='" + b.memberId + "'>");
                    out.println("<button type='submit'>Return</button>");
                    out.println("</form>");
                }

                out.println("</td>");
                out.println("</tr>");
            }

            out.println("</table>");

            out.println("<h3>Borrow a Book</h3>");
            out.println("<form method='post' action='/borrowings'>");
            out.println("Book Code: <input type='number' name='bookCode'><br>");
            out.println("Member ID: <input type='number' name='memberId'><br>");
            out.println("<input type='hidden' name='action' value='borrow'>");
            out.println("<button type='submit'>Borrow</button>");
            out.println("</form>");

        } catch (SQLException e) {
            e.printStackTrace();
            out.println("<p style='color:red;'>Error loading borrowings: " + e.getMessage() + "</p>");
        }

        out.println("</body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String action = request.getParameter("action");

        try {
            if ("borrow".equalsIgnoreCase(action)) {
                int bookCode = Integer.parseInt(request.getParameter("bookCode"));
                int memberId = Integer.parseInt(request.getParameter("memberId"));
                BorrowingDB.insertBorrowing(bookCode, memberId);
            } else if ("return".equalsIgnoreCase(action)) {
                int bookCode = Integer.parseInt(request.getParameter("bookCode"));
                int memberId = Integer.parseInt(request.getParameter("memberId"));
                BorrowingDB.returnBorrowing(bookCode, memberId);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            response.setStatus(422);
            response.getWriter().println("Error: " + e.getMessage());
            return;
        }

        response.sendRedirect("/borrowings");
    }
}