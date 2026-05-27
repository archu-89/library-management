package com.library.dao;

import com.library.model.Book;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class BookDao {

    private final JdbcTemplate jdbcTemplate;

    public BookDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // ---------------- ADD BOOK ----------------
    public void addBook(Book book) {

        // Duplicate ISBN check (business safety)
        if (findByIsbn(book.getIsbn()) != null) {
            throw new RuntimeException("Duplicate ISBN not allowed");
        }

        String sql = """
            INSERT INTO BOOKS
            (ID, TITLE, AUTHOR, ISBN, GENRE, AISLE, AVAILABLE)
            VALUES (?, ?, ?, ?, ?, ?, ?)
        """;

        try {
            jdbcTemplate.update(
                sql,
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getIsbn(),
                book.getGenre(),
                book.getAisle(),
                book.getAvailable()
            );
        } catch (DuplicateKeyException e) {
            throw new RuntimeException("Duplicate Book ID not allowed");
        }
    }

    // ---------------- LIST ALL BOOKS ----------------
    public List<Book> list() {
        return jdbcTemplate.query(
            "SELECT * FROM BOOKS",
            this::mapRow
        );
    }

    // ---------------- FIND BY ID ----------------
    public Book findById(int id) {
        List<Book> books = jdbcTemplate.query(
            "SELECT * FROM BOOKS WHERE ID = ?",
            this::mapRow,
            id
        );
        return books.isEmpty() ? null : books.get(0);
    }

    // ---------------- FIND BY ISBN ----------------
    public Book findByIsbn(String isbn) {
        List<Book> books = jdbcTemplate.query(
            "SELECT * FROM BOOKS WHERE ISBN = ?",
            this::mapRow,
            isbn
        );
        return books.isEmpty() ? null : books.get(0);
    }

    // ---------------- FIND BY AVAILABILITY ----------------
    public List<Book> findByAvailability(int status) {
        return jdbcTemplate.query(
            "SELECT * FROM BOOKS WHERE AVAILABLE = ?",
            this::mapRow,
            status
        );
    }

    // ---------------- UPDATE BOOK (ADMIN) ----------------
    public int updateBook(int id, String title) {
        return jdbcTemplate.update(
            "UPDATE BOOKS SET TITLE = ? WHERE ID = ?",
            title, id
        );
    }

    // ---------------- UPDATE AVAILABILITY ----------------
    public int updateAvailability(int id, int status) {
        return jdbcTemplate.update(
            "UPDATE BOOKS SET AVAILABLE = ? WHERE ID = ?",
            status, id
        );
    }

    // ---------------- DELETE BOOK ----------------
    public int deleteBook(int id) {
        return jdbcTemplate.update(
            "DELETE FROM BOOKS WHERE ID = ?",
            id
        );
    }

    // ---------------- ROW MAPPER ----------------
    private Book mapRow(ResultSet rs, int rowNum) throws SQLException {
        Book book = new Book();
        book.setId(rs.getInt("ID"));
        book.setTitle(rs.getString("TITLE"));
        book.setAuthor(rs.getString("AUTHOR"));
        book.setIsbn(rs.getString("ISBN"));
        book.setGenre(rs.getString("GENRE"));
        book.setAisle(rs.getString("AISLE"));
        book.setAvailable(rs.getInt("AVAILABLE"));
        return book;
    }
}
