package com.moviebooking.movie_ticket_booking.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.moviebooking.movie_ticket_booking.model.Seat;

@Repository
public class SeatDao {
    @Autowired private JdbcTemplate jdbc;

    public List<Seat> getByMovieId(Long movieId) {
        try {
            String sql = "SELECT * FROM seat WHERE movie_id = ?";
            return jdbc.query(sql, new Object[]{movieId}, (rs, rowNum) -> {
                Seat s = new Seat();
                s.setId(rs.getLong("id"));
                s.setSeatNumber(rs.getString("seat_number"));
                s.setBooked(rs.getBoolean("is_booked"));
                s.setMovieId(rs.getLong("movie_id"));
                return s;
            });
        } catch (Exception e) {
            throw new RuntimeException("Failed to get seats by movie ID: " + e.getMessage(), e);
        }
    }

    public void markAsBooked(Long seatId) {
        try {
            String sql = "UPDATE seat SET is_booked = true WHERE id = ?";
            jdbc.update(sql, seatId);
        } catch (Exception e) {
            throw new RuntimeException("Failed to mark seat as booked: " + e.getMessage(), e);
        }
    }

    public Long create(Seat seat) {
        String sql = "INSERT INTO seat (seat_number, is_booked, movie_id) VALUES (?, ?, ?)";
        jdbc.update(sql, seat.getSeatNumber(), seat.isBooked(), seat.getMovieId());
        return jdbc.queryForObject("SELECT LAST_INSERT_ID()", Long.class);
    }

    public int update(Seat seat) {
        String sql = "UPDATE seat SET seat_number = ?, is_booked = ?, movie_id = ? WHERE id = ?";
        return jdbc.update(sql, seat.getSeatNumber(), seat.isBooked(), seat.getMovieId(), seat.getId());
    }

    public int delete(Long id) {
        String sql = "DELETE FROM seat WHERE id = ?";
        return jdbc.update(sql, id);
    }
}