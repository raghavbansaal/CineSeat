package com.moviebooking.movie_ticket_booking.dao;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class BookingDao {
    @Autowired private JdbcTemplate jdbc;

    public void createBooking(Long userId, Long seatId) {
        try {
            String sql = "INSERT INTO booking (user_id, seat_id, booking_time) VALUES (?, ?, ?)";
            jdbc.update(sql, userId, seatId, LocalDateTime.now());
        } catch (Exception e) {
            throw new RuntimeException("Failed to create booking: " + e.getMessage(), e);
        }
    }
}