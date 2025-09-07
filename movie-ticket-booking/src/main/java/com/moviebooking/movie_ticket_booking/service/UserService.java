package com.moviebooking.movie_ticket_booking.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.moviebooking.movie_ticket_booking.dao.UserDao;
import com.moviebooking.movie_ticket_booking.model.User;

@Service
public class UserService {
    @Autowired private UserDao dao;

    public void register(User user) {
        dao.save(user);
    }

    public User getByUsername(String username) {
        return dao.findByUsername(username);
    }
}