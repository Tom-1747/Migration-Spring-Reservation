package com.example.hotel.controller;

import com.example.hotel.model.Reservation;
import com.example.hotel.service.ReservationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservation")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping
    public List<Reservation> getAllReservations() {
        return reservationService.getAllReservations();
    }

    @PostMapping
    public ResponseEntity<?> createReservation(@RequestBody Reservation reservation) {
        String result = reservationService.addReservation(reservation);

        if (result.contains("Error")) {
            HttpStatus status = result.contains("already booked")
                    ? HttpStatus.CONFLICT
                    : HttpStatus.BAD_REQUEST;
            return new ResponseEntity<>(result, status);
        }

        return new ResponseEntity<>(reservationService.getAllReservations(), HttpStatus.OK);
    }
}