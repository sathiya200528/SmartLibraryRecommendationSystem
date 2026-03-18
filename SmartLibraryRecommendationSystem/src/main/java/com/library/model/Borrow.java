package com.library.model;

import java.time.LocalDate;

public class Borrow {

    private int borrowId;
    private int userId;
    private int bookId;
    private LocalDate borrowDate;

    public Borrow() {}

    public Borrow(int userId, int bookId, LocalDate borrowDate) {
        this.userId = userId;
        this.bookId = bookId;
        this.borrowDate = borrowDate;
    }

    public int getBorrowId() {
        return borrowId;
    }

    public void setBorrowId(int borrowId) {
        this.borrowId = borrowId;
    }

    public int getUserId() {
        return userId;
    }

    public int getBookId() {
        return bookId;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }
}