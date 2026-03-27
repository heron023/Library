package org.example;

import java.time.LocalDate;

public class Borrowing {

    final Integer bookCode;
    final Integer memberId;
    final LocalDate borrowDate;
    final LocalDate returnDate;
    public Borrowing(Integer bookCode, Integer memberId, LocalDate borrowDate, LocalDate returnDate) {
        this.bookCode = bookCode;
        this.memberId = memberId;
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
    }
}
