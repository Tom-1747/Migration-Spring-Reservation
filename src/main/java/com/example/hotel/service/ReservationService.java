package com.example.hotel.service;

import com.example.hotel.model.Reservation;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ReservationService {

    private final List<Reservation> reservations = new ArrayList<>();

    public List<Reservation> getAllReservations() {
        return reservations;
    }

    public String addReservation(Reservation reservation) {

        if (reservation.getRoomNumber() < 1 || reservation.getRoomNumber() > 9) {
            return "Error: room number must be between 1 and 9";
        }

        for (Reservation r : reservations) {
            if (r.getRoomNumber() == reservation.getRoomNumber() &&
                    r.getReservationDate().equals(reservation.getReservationDate())) {
                return "Error: room already booked on this date";
            }
        }

        reservations.add(reservation);
        return "Reservation added successfully";
    }
}
