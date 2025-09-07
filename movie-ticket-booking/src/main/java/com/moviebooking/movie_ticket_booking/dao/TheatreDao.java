package com.moviebooking.movie_ticket_booking.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.moviebooking.movie_ticket_booking.model.Theatre;

@Repository
public class TheatreDao {
    @Autowired private JdbcTemplate jdbc;

    public List<Theatre> getAll() {
        try {
            String sql = "SELECT * FROM theatre";
            return jdbc.query(sql, (rs, rowNum) -> {
                Theatre t = new Theatre();
                t.setId(rs.getLong("id"));
                t.setName(rs.getString("name"));
                t.setLocation(rs.getString("location"));
                return t;
            });
        } catch (Exception e) {
            throw new RuntimeException("Failed to get all theatres: " + e.getMessage(), e);
        }
    }

    public Long create(Theatre theatre) {
        String sql = "INSERT INTO theatre (name, location) VALUES (?, ?)";
        jdbc.update(sql, theatre.getName(), theatre.getLocation());
        return jdbc.queryForObject("SELECT LAST_INSERT_ID()", Long.class);
    }

    public int update(Theatre theatre) {
        String sql = "UPDATE theatre SET name = ?, location = ? WHERE id = ?";
        return jdbc.update(sql, theatre.getName(), theatre.getLocation(), theatre.getId());
    }

    public int delete(Long id) {
        String sql = "DELETE FROM theatre WHERE id = ?";
        return jdbc.update(sql, id);
    }
}