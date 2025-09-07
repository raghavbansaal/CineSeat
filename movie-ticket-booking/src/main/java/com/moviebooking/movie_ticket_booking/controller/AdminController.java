package com.moviebooking.movie_ticket_booking.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.moviebooking.movie_ticket_booking.dao.MovieDao;
import com.moviebooking.movie_ticket_booking.dao.SeatDao;
import com.moviebooking.movie_ticket_booking.dao.TheatreDao;
import com.moviebooking.movie_ticket_booking.model.Movie;
import com.moviebooking.movie_ticket_booking.model.Seat;
import com.moviebooking.movie_ticket_booking.model.Theatre;

@RestController
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {
    @Autowired private TheatreDao theatreDao;
    @Autowired private MovieDao movieDao;
    @Autowired private SeatDao seatDao;

    // THEATRE
    @PostMapping("/theatres")
    public ResponseEntity<?> createTheatre(@RequestBody Theatre theatre) {
        Long id = theatreDao.create(theatre);
        return ResponseEntity.ok(Map.of("id", id));
    }

    @PutMapping("/theatres/{id}")
    public ResponseEntity<?> updateTheatre(@PathVariable Long id, @RequestBody Theatre theatre) {
        theatre.setId(id);
        return ResponseEntity.ok(Map.of("updated", theatreDao.update(theatre)));
    }

    @DeleteMapping("/theatres/{id}")
    public ResponseEntity<?> deleteTheatre(@PathVariable Long id) {
        return ResponseEntity.ok(Map.of("deleted", theatreDao.delete(id)));
    }

    // MOVIE
    @PostMapping("/movies")
    public ResponseEntity<?> createMovie(@RequestBody Movie movie) {
        Long id = movieDao.create(movie);
        return ResponseEntity.ok(Map.of("id", id));
    }

    @PutMapping("/movies/{id}")
    public ResponseEntity<?> updateMovie(@PathVariable Long id, @RequestBody Movie movie) {
        movie.setId(id);
        return ResponseEntity.ok(Map.of("updated", movieDao.update(movie)));
    }

    @DeleteMapping("/movies/{id}")
    public ResponseEntity<?> deleteMovie(@PathVariable Long id) {
        return ResponseEntity.ok(Map.of("deleted", movieDao.delete(id)));
    }

    // SEAT
    @PostMapping("/seats")
    public ResponseEntity<?> createSeat(@RequestBody Seat seat) {
        Long id = seatDao.create(seat);
        return ResponseEntity.ok(Map.of("id", id));
    }

    @PutMapping("/seats/{id}")
    public ResponseEntity<?> updateSeat(@PathVariable Long id, @RequestBody Seat seat) {
        seat.setId(id);
        return ResponseEntity.ok(Map.of("updated", seatDao.update(seat)));
    }

    @DeleteMapping("/seats/{id}")
    public ResponseEntity<?> deleteSeat(@PathVariable Long id) {
        return ResponseEntity.ok(Map.of("deleted", seatDao.delete(id)));
    }
}


