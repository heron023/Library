package org.example;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class MemberServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");
        try {
            List<Member> members = MemberDB.getAllMembers();
            PrintWriter out = response.getWriter();

            out.println("<html><body>");
            out.println("<h2>Members</h2>");
            out.println("<table border='1'>");
            out.println("<tr><th>ID</th><th>Name</th><th>Emile</th><th>JoinDate</th><th>Actions</th></tr>");
            for (Member m : members) {
                out.println("<tr>");
                out.println("<td>" + m.id+ "</td>");
                out.println("<td>" + m.name + "</td>");
                out.println("<td>" + m.email + "</td>");
                out.println("<td>" + m.joinDate + "</td>");
                out.println("<td>");

                out.println("<form method='post' style='display:inline;' action='/members'>");
                out.println("<input type='hidden' name='method' value='delete'>");
                out.println("<input type='hidden' name='code' value='" + m.id + "'>");
                out.println("<button type='submit'>Delete</button>");
                out.println("</form>");

                out.println("<form method='post' style='display:inline;' action='/members'>");
                out.println("<input type='hidden' name='method' value='put'>");
                out.println("<input type='hidden' name='id' value='" + m.id + "'>");
                out.println("Name: <input name='name' value='" + m.name + "'>");
                out.println("Email: <input name='email' value='" + m.email + "'>");
                out.println("Join Date: <input type='date' name='joinDate' value='" + m.joinDate + "'>");
                out.println("<button type='submit'>Update</button>");
                out.println("</form>");



                out.println("</td>");
                out.println("</tr>");
            }

            out.println("</table>");
            out.println("<h3>Add Member</h3>");
            out.println("<form method='post' action='/members'>");
            out.println("Name: <input type='text' name='name' required><br>");
            out.println("Email: <input type='email' name='email' required><br>");
            out.println("<button type='submit'>Add</button>");
            out.println("</form>");

            out.println("</body></html>");

        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().println("Error loading members");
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

            String name = request.getParameter("name");
            String email = request.getParameter("email");
            LocalDate joinDate = LocalDate.now();

            MemberDB.insertMember(new Member(null, name, email, joinDate));

        } catch (Exception e) {
            e.printStackTrace();
        }

        response.sendRedirect("/members");
    }

    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response) throws IOException {

        try {

            int id = Integer.parseInt(request.getParameter("id"));
            String name = request.getParameter("name");
            String email = request.getParameter("email");
            LocalDate joinDate = LocalDate.parse(request.getParameter("joinDate"));

            MemberDB.updateMember(id, name, email, joinDate);

        } catch (Exception e) {
            e.printStackTrace();
        }

        response.sendRedirect("/members");
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            int id = Integer.parseInt(request.getParameter("code"));
            MemberDB.deleteMember(id);

        } catch (SQLException e) {
            e.printStackTrace();
        }

        response.sendRedirect("/members");
    }
}
