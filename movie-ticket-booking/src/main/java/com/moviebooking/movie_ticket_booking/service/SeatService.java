package com.moviebooking.movie_ticket_booking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.moviebooking.movie_ticket_booking.dao.SeatDao;
import com.moviebooking.movie_ticket_booking.model.Seat;

@Service
public class SeatService {
    @Autowired private SeatDao dao;

    public List<Seat> getByMovieId(Long movieId) {
        return dao.getByMovieId(movieId);
    }

    public void markAsBooked(Long seatId) {
        dao.markAsBooked(seatId);
    }
}