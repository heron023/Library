package org.example;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BookServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");
        try {
            List<Book> books = BookDB.getAllBooks();
            PrintWriter out = response.getWriter();

            out.println("<html><body>");
            out.println("<h2>Books</h2>");
            out.println("<table border='1'>");
            out.println("<tr><th>Code</th><th>Title</th><th>Author</th><th>Actions</th></tr>");
            for (Book b : books) {
                out.println("<tr>");
                out.println("<td>" + b.code + "</td>");
                out.println("<td>" + b.title + "</td>");
                out.println("<td>" + b.author + "</td>");
                out.println("<td>");

                out.println("<form method='post' style='display:inline;' action='/books'>");
                out.println("<input type='hidden' name='method' value='delete'>");
                out.println("<input type='hidden' name='code' value='" + b.code + "'>");
                out.println("<button type='submit'>Delete</button>");
                out.println("</form>");

                out.println("<form method='post' style='display:inline;' action='/books'>");
                out.println("<input type='hidden' name='method' value='put'>");
                out.println("<input type='hidden' name='code' value='" + b.code + "'>");
                out.println("<input name='title' value='" + b.title + "'>");
                out.println("<input name='author' value='" + b.author + "'>");
                out.println("<button type='submit'>Update</button>");
                out.println("</form>");

                out.println("</td>");
                out.println("</tr>");
            }

            out.println("</table>");
            out.println("<h3>Add Book</h3>");
            out.println("<form method='post' action='/books'>");
            out.println("Title: <input type='text' name='title'><br>");
            out.println("Author: <input type='text' name='author'><br>");
            out.println("<button type='submit'>Add</button>");
            out.println("</form>");

            out.println("</body></html>");

        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().println("Error loading books");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String method = request.getParameter("method");

        try {
            if ("put".equalsIgnoreCase(method)) {
                doPut(request, response);
                return;
            }

            if ("delete".equalsIgnoreCase(method)) {
                doDelete(request, response);
                return;
            }

            String title = request.getParameter("title");
            String author = request.getParameter("author");

            BookDB.insertBook(new Book(null, title, author));

        } catch (SQLException e) {
            e.printStackTrace();
        }

        response.sendRedirect("/books");
    }

    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            int code = Integer.parseInt(request.getParameter("code"));
            String title = request.getParameter("title");
            String author = request.getParameter("author");

            BookDB.updateBook(code, title, author);

        } catch (SQLException e) {
            e.printStackTrace();
        }

        response.sendRedirect("/books");
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            int code = Integer.parseInt(request.getParameter("code"));
            BookDB.deleteBook(code);

        } catch (SQLException e) {
            e.printStackTrace();
        }

        response.sendRedirect("/books");
    }
}
