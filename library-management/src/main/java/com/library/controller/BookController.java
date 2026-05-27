package com.library.controller;

import com.library.model.Book;
import com.library.service.BookService;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService service;

    @PostMapping
    public void add(@RequestBody Book book) {
        service.addBook(book);
    }

    @GetMapping
    public List<Book> listAll() {
        return service.list();
    }

    @GetMapping("/available")
    public List<Book> availableBooks() {
        return service.getAvailableBooks();
    }

    @GetMapping("/issued")
    public List<Book> issuedBooks() {
        return service.getIssuedBooks();
    }
}
