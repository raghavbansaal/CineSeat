package com.moviebooking.movie_ticket_booking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.moviebooking.movie_ticket_booking.model.Movie;
import com.moviebooking.movie_ticket_booking.service.MovieService;

@RestController
@RequestMapping("/movies")
public class MovieController {
    @Autowired private MovieService movieService;

    @GetMapping("/theatre/{theatreId}")
    public List<Movie> byTheatre(@PathVariable Long theatreId) {
        return movieService.getByTheatreId(theatreId);
    }
}


