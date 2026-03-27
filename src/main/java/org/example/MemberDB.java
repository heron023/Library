package org.example;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MemberDB {

    public static List<Member> getAllMembers() throws SQLException {

        List<Member> members = new ArrayList<>();
        Connection conn = DBConnection.getInstance().getConnection();


        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(SQL.SELECT_Members)) {

            while (rs.next()) {

                Member m = new Member(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getDate("join_date").toLocalDate()
                );
                members.add(m);
            }
        }

        return members;
    }

    public static void insertMember(Member member) throws SQLException {
        Connection conn = DBConnection.getInstance().getConnection();
        try (PreparedStatement ps = conn.prepareStatement(SQL.INSERT_PREPARED_Member)) {

            ps.setString(1, member.name);
            ps.setString(2, member.email);
            ps.setDate(3, Date.valueOf(member.joinDate));
            ps.executeUpdate();
        }
    }

    public static void updateMember(int id, String name, String email, LocalDate joinDate) throws SQLException {
        Connection conn = DBConnection.getInstance().getConnection();
        try (PreparedStatement ps = conn.prepareStatement(SQL.UPDATE_Member)) {

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setDate(3, Date.valueOf(joinDate));

            ps.setInt(4, id);
            ps.executeUpdate();
        }
    }

    public static void deleteMember(int id) throws SQLException {
        Connection conn = DBConnection.getInstance().getConnection();
        try (PreparedStatement ps = conn.prepareStatement(SQL.DELETE_Member)) {

            ps.setInt(1, id);

            ps.executeUpdate();
        }
    }
}

