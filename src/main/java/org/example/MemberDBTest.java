package org.example;

import org.junit.jupiter.api.*;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class MemberDBTest {

    private Integer testMemberId;

    @BeforeAll
    void setup() throws SQLException {

        Member member = new Member(null, "Test User", "testuser@example.com", LocalDate.now());
        MemberDB.insertMember(member);

        List<Member> members = MemberDB.getAllMembers();
        testMemberId = members.stream()
                .filter(m -> m.email.equals("testuser@example.com"))
                .map(m -> m.id)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Test member not found"));
    }

    @Test
    void testInsertMember() throws SQLException {
        Member member = new Member(null, "Another User", "another@example.com", LocalDate.now());
        MemberDB.insertMember(member); // void

        List<Member> members = MemberDB.getAllMembers();
        boolean found = members.stream()
                .anyMatch(m -> m.email.equals("another@example.com"));
        assertTrue(found, "Inserted member should exist in DB");
    }

    @Test
    void testUpdateMember() throws SQLException {
        MemberDB.updateMember(testMemberId, "Updated User", "updated@example.com", LocalDate.now());

        List<Member> members = MemberDB.getAllMembers();
        boolean found = members.stream()
                .anyMatch(m -> m.id.equals(testMemberId) && m.name.equals("Updated User"));
        assertTrue(found, "Member should be updated in DB");
    }

    @Test
    void testDeleteMember() throws SQLException {
        MemberDB.deleteMember(testMemberId);

        List<Member> members = MemberDB.getAllMembers();
        boolean exists = members.stream()
                .anyMatch(m -> m.id.equals(testMemberId));
        assertFalse(exists, "Member should be deleted from DB");
    }
}