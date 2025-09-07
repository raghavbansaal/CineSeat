package com.moviebooking.movie_ticket_booking.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.moviebooking.movie_ticket_booking.model.Movie;

@Repository
public class MovieDao {
    @Autowired private JdbcTemplate jdbc;

    public List<Movie> getByTheatreId(Long theatreId) {
        try {
            String sql = "SELECT * FROM movie WHERE theatre_id = ?";
            return jdbc.query(sql, new Object[]{theatreId}, (rs, rowNum) -> {
                Movie m = new Movie();
                m.setId(rs.getLong("id"));
                m.setTitle(rs.getString("title"));
                m.setGenre(rs.getString("genre"));
                m.setTheatreId(rs.getLong("theatre_id"));
                return m;
            });
        } catch (Exception e) {
            throw new RuntimeException("Failed to get movies by theatre ID: " + e.getMessage(), e);
        }
    }

    public Long create(Movie movie) {
        String sql = "INSERT INTO movie (title, genre, theatre_id) VALUES (?, ?, ?)";
        jdbc.update(sql, movie.getTitle(), movie.getGenre(), movie.getTheatreId());
        return jdbc.queryForObject("SELECT LAST_INSERT_ID()", Long.class);
    }

    public int update(Movie movie) {
        String sql = "UPDATE movie SET title = ?, genre = ?, theatre_id = ? WHERE id = ?";
        return jdbc.update(sql, movie.getTitle(), movie.getGenre(), movie.getTheatreId(), movie.getId());
    }

    public int delete(Long id) {
        String sql = "DELETE FROM movie WHERE id = ?";
        return jdbc.update(sql, id);
    }
}