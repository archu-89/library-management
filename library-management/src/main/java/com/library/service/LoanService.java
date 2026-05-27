package com.library.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.library.dao.LoanRequestDao;
import com.library.model.LoanRequest;

@Service
public class LoanService {

    @Autowired
    private LoanRequestDao loanRequestDao;

    @Autowired
    private BookService bookService;

    // USER REQUESTS BOOK
    public void requestBook(int bookId, int userId) {
        loanRequestDao.createRequest(bookId, userId);
    }

    // ✅ ADMIN APPROVES REQUEST (THIS IS THE KEY METHOD)
    public void approveRequest(long requestId, int days) {

        LoanRequest req = loanRequestDao.findById(requestId);

        if (req == null) {
            throw new RuntimeException("Request not found");
        }

        if (req.isApproved()) {
            throw new RuntimeException("Request already approved");
        }

        LocalDate dueDate = LocalDate.now().plusDays(days);

        loanRequestDao.approve(requestId, days, dueDate);
        bookService.markIssued(req.getBookId());

        System.out.println("✅ APPROVED REQUEST ID: " + requestId);
    }

    // ADMIN VIEW PENDING REQUESTS
    public List<LoanRequest> getPendingRequests() {
        return loanRequestDao.findPendingRequests();
    }

    // ADMIN MARKS BOOK RETURNED
    public void returnBook(int bookId) {
        bookService.markReturned(bookId);
    }
}
