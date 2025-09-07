package com.moviebooking.movie_ticket_booking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.moviebooking.movie_ticket_booking.dao.TheatreDao;
import com.moviebooking.movie_ticket_booking.model.Theatre;

@RestController
@RequestMapping("/theatres")
public class TheatreController {
    @Autowired private TheatreDao theatreDao;

    @GetMapping
    public List<Theatre> list() {
        return theatreDao.getAll();
    }
}


