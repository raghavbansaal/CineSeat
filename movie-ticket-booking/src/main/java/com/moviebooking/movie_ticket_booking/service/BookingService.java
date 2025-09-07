package com.moviebooking.movie_ticket_booking.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.moviebooking.movie_ticket_booking.dao.BookingDao;

@Service
public class BookingService {
    @Autowired private BookingDao dao;

    public void bookSeat(Long userId, Long seatId) {
        dao.createBooking(userId, seatId);
    }
}