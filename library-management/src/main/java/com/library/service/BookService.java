package com.library.service;

import com.library.dao.BookDao;
import com.library.model.Book;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    @Autowired
    private BookDao dao;

    // ---------------- ADMIN OPERATIONS ----------------

    public void addBook(Book book) {
        dao.addBook(book);
    }

    public List<Book> list() {
        return dao.list();
    }

    public List<Book> getAvailableBooks() {
        return dao.findByAvailability(1);
    }

    public List<Book> getIssuedBooks() {
        return dao.findByAvailability(0);
    }

    public void update(int id, String title) {
        dao.updateBook(id, title);
    }

    public void delete(int id) {
        dao.deleteBook(id);
    }

    // ---------------- STATUS UPDATE (USED BY LOAN SERVICE) ----------------

    public void markIssued(int bookId) {
        dao.updateAvailability(bookId, 0);
    }

    public void markReturned(int bookId) {
        dao.updateAvailability(bookId, 1);
    }

    public Book findById(int bookId) {
        return dao.findById(bookId);
    }
}
