package com.moviebooking.movie_ticket_booking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.moviebooking.movie_ticket_booking.model.Seat;
import com.moviebooking.movie_ticket_booking.service.SeatService;

@RestController
@RequestMapping("/seats")
public class SeatController {
    @Autowired private SeatService seatService;

    @GetMapping("/movie/{movieId}")
    public List<Seat> byMovie(@PathVariable Long movieId) {
        return seatService.getByMovieId(movieId);
    }
}


