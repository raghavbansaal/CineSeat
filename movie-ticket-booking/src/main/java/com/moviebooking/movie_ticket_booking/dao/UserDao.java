package com.moviebooking.movie_ticket_booking.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.moviebooking.movie_ticket_booking.model.User;

@Repository
public class UserDao {
    @Autowired private JdbcTemplate jdbc;

    public void save(User user) {
        try {
            String sql = "INSERT INTO user (username, password, role) VALUES (?, ?, ?)";
            jdbc.update(sql, user.getUsername(), user.getPassword(), user.getRole());
        } catch (Exception e) {
            throw new RuntimeException("Failed to save user: " + e.getMessage(), e);
        }
    }

    public User findByUsername(String username) {
        try {
            String sql = "SELECT * FROM user WHERE username = ?";
            return jdbc.queryForObject(sql, new Object[]{username}, (rs, rowNum) -> {
                User u = new User();
                u.setId(rs.getLong("id"));
                u.setUsername(rs.getString("username"));
                u.setPassword(rs.getString("password"));
                u.setRole(rs.getString("role"));
                return u;
            });
        } catch (EmptyResultDataAccessException e) {
            return null; // User not found
        } catch (Exception e) {
            throw new RuntimeException("Failed to find user by username: " + e.getMessage(), e);
        }
    }
}