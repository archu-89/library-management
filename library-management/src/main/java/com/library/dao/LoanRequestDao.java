package com.library.dao;

import com.library.model.LoanRequest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class LoanRequestDao {

    private final JdbcTemplate jdbcTemplate;

    public LoanRequestDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // CREATE REQUEST
    public void createRequest(int bookId, int userId) {
        jdbcTemplate.update(
            "INSERT INTO LOAN_REQUESTS (REQUEST_ID, BOOK_ID, USER_ID, REQUEST_DATE, APPROVED) " +
            "VALUES (?, ?, ?, CURRENT_DATE, false)",
            System.currentTimeMillis(), bookId, userId
        );
    }

    // FIND REQUEST BY ID
    public LoanRequest findById(long requestId) {
        return jdbcTemplate.queryForObject(
            "SELECT * FROM LOAN_REQUESTS WHERE REQUEST_ID = ?",
            (rs, rowNum) -> {
                LoanRequest r = new LoanRequest();
                r.setRequestId(rs.getLong("REQUEST_ID"));
                r.setBookId(rs.getInt("BOOK_ID"));
                r.setUserId(rs.getInt("USER_ID"));
                r.setApproved(rs.getBoolean("APPROVED"));
                r.setLoanDays(rs.getInt("LOAN_DAYS"));
                if (rs.getDate("DUE_DATE") != null) {
                    r.setDueDate(rs.getDate("DUE_DATE").toLocalDate());
                }
                return r;
            },
            requestId
        );
    }

    public List<LoanRequest> findActiveLoans() {
        return jdbcTemplate.query(
            "SELECT * FROM LOAN_REQUESTS WHERE APPROVED = true AND DUE_DATE >= CURRENT_DATE",
            (rs, rowNum) -> {
                LoanRequest r = new LoanRequest();
                r.setRequestId(rs.getLong("REQUEST_ID"));
                r.setBookId(rs.getInt("BOOK_ID"));
                r.setUserId(rs.getInt("USER_ID"));
                r.setApproved(true);
                r.setLoanDays(rs.getInt("LOAN_DAYS"));
                r.setDueDate(rs.getDate("DUE_DATE").toLocalDate());
                return r;
            }
        );
    }

    // ✅ THIS IS THE IMPORTANT METHOD
    public List<LoanRequest> findPendingRequests() {
        return jdbcTemplate.query(
            "SELECT * FROM LOAN_REQUESTS WHERE APPROVED = false",
            (rs, rowNum) -> {
                LoanRequest r = new LoanRequest();
                r.setRequestId(rs.getLong("REQUEST_ID"));
                r.setBookId(rs.getInt("BOOK_ID"));
                r.setUserId(rs.getInt("USER_ID"));
                r.setApproved(rs.getBoolean("APPROVED"));
                r.setLoanDays(rs.getInt("LOAN_DAYS"));
                return r;
            }
        );
    }

    // APPROVE REQUEST
    public void approve(long requestId, int loanDays, java.time.LocalDate dueDate) {
        jdbcTemplate.update(
            "UPDATE LOAN_REQUESTS SET APPROVED=true, LOAN_DAYS=?, DUE_DATE=? WHERE REQUEST_ID=?",
            loanDays, dueDate, requestId
        );
    }
}
