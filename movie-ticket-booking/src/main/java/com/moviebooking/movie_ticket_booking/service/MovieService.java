package com.moviebooking.movie_ticket_booking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.moviebooking.movie_ticket_booking.dao.MovieDao;
import com.moviebooking.movie_ticket_booking.model.Movie;

@Service
public class MovieService {
    @Autowired private MovieDao dao;

    public List<Movie> getByTheatreId(Long theatreId) {
        return dao.getByTheatreId(theatreId);
    }
}