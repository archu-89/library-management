package com.library.dao;

import com.library.model.User;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class UserDao {

    private final JdbcTemplate jdbcTemplate;

    public UserDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // ---------------- ADD USER ----------------
    public void addUser(User user) {
        String sql = "INSERT INTO USERS (USER_ID, NAME, EMAIL) VALUES (?, ?, ?)";
        jdbcTemplate.update(
            sql,
            user.getUserId(),
            user.getName(),
            user.getEmail()
        );
    }

    // ---------------- FIND BY USER ID ----------------
    public User findById(int userId) {
        List<User> users = jdbcTemplate.query(
            "SELECT * FROM USERS WHERE USER_ID = ?",
            this::mapRow,
            userId
        );
        return users.isEmpty() ? null : users.get(0);
    }

    // ---------------- LIST ALL USERS ----------------
    public List<User> list() {
        return jdbcTemplate.query(
            "SELECT * FROM USERS",
            this::mapRow
        );
    }

    // ---------------- DELETE USER ----------------
    public int delete(int userId) {
        return jdbcTemplate.update(
            "DELETE FROM USERS WHERE USER_ID = ?",
            userId
        );
    }

    // ---------------- ROW MAPPER ----------------
    private User mapRow(ResultSet rs, int rowNum) throws SQLException {
        User user = new User();
        user.setUserId(rs.getInt("USER_ID"));
        user.setName(rs.getString("NAME"));
        user.setEmail(rs.getString("EMAIL"));
        return user;
    }
}
