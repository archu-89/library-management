package com.library.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.library.model.LoanRequest;
import com.library.service.LoanService;

@RestController
@RequestMapping("/loans")
public class LoanController {

    @Autowired
    private LoanService loanService;
    @GetMapping("/active")
    public List<LoanRequest> activeLoans() {
        return ((Object) loanService).getActiveLoans();
    }
    // User requests a book
    @PostMapping("/request")
    public void requestBook(@RequestParam int bookId,
                            @RequestParam int userId) {
        loanService.requestBook(bookId, userId);
    }

    @PutMapping("/approve/{requestId}")
    public void approve(@PathVariable long requestId,
                        @RequestParam int days) {
        loanService.approveRequest(requestId, days);
    }

    @GetMapping("/pending")
    public List<LoanRequest> pendingRequests() {
        return loanService.getPendingRequests();
    }

    // Admin marks return
    @PutMapping("/return/{bookId}")
    public void returnBook(@PathVariable int bookId) {
        loanService.returnBook(bookId);
    }


}
