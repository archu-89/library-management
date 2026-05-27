package com.library.model;

import java.time.LocalDate;

public class LoanRequest {

    private long requestId;   // ✅ change to long
    private int bookId;
    private int userId;
    private boolean approved;
    private int loanDays;
    private LocalDate dueDate;

    public long getRequestId() {
        return requestId;
    }

    public void setRequestId(long requestId) {
        this.requestId = requestId;
    }

    public int getBookId() {
        return bookId;
    }
    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public int getUserId() {
        return userId;
    }
    public void setUserId(int userId) {
        this.userId = userId;
    }

    public boolean isApproved() {
        return approved;
    }
    public void setApproved(boolean approved) {
        this.approved = approved;
    }

    public int getLoanDays() {
        return loanDays;
    }
    public void setLoanDays(int loanDays) {
        this.loanDays = loanDays;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }
    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
    public int getDaysLeft() {
        if (dueDate == null) return 0;
        return (int) java.time.temporal.ChronoUnit.DAYS
                .between(java.time.LocalDate.now(), dueDate);
    }

}
