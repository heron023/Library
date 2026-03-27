package org.example;

import java.time.LocalDate;

public class Member {
    final Integer id;
    final String name;
    final String email;
    final LocalDate joinDate;

    public Member(Integer id, String name, String email, LocalDate joinDate) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.joinDate = joinDate;
    }
}
