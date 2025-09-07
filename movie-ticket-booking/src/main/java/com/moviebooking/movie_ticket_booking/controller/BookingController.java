package com.moviebooking.movie_ticket_booking.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.moviebooking.movie_ticket_booking.dao.UserDao;
import com.moviebooking.movie_ticket_booking.model.User;
import com.moviebooking.movie_ticket_booking.service.BookingService;
import com.moviebooking.movie_ticket_booking.service.SeatService;

@RestController
@RequestMapping("/bookings")
public class BookingController {
    @Autowired private BookingService bookingService;
    @Autowired private SeatService seatService;
    @Autowired private UserDao userDao;

    @PostMapping
    public ResponseEntity<?> book(@RequestBody Map<String, Long> request, Authentication auth) {
        Long seatId = request.get("seatId");
        if (seatId == null) {
            return ResponseEntity.badRequest().body("seatId is required");
        }

        // username is stored as principal in our simple security context
        String username = auth != null ? String.valueOf(auth.getPrincipal()) : null;
        if (username == null) {
            return ResponseEntity.status(401).body("Unauthorized");
        }

        // Map username -> userId
        User u = userDao.findByUsername(username);
        if (u == null) {
            return ResponseEntity.status(404).body("User not found");
        }
        Long userId = u.getId();

        bookingService.bookSeat(userId, seatId);
        seatService.markAsBooked(seatId);
        return ResponseEntity.ok("Booked");
    }
}


