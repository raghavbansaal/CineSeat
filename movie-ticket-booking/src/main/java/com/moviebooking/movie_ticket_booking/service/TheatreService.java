package com.moviebooking.movie_ticket_booking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.moviebooking.movie_ticket_booking.dao.TheatreDao;
import com.moviebooking.movie_ticket_booking.model.Theatre;

@Service
public class TheatreService {
    @Autowired private TheatreDao dao;

    public List<Theatre> getAll() {
        return dao.getAll();
    }
}