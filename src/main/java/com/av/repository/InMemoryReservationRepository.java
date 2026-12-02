package com.av.repository;

import com.av.model.Reservation;

import java.util.ArrayList;
import java.util.List;

public class InMemoryReservationRepository
        implements ReservationRepository {

    private final List<Reservation> reservations =
            new ArrayList<>();

    @Override
    public void ajouter(Reservation reservation) {
        reservations.add(reservation);
    }

    @Override
    public List<Reservation> findAll() {
        return new ArrayList<>(reservations);
    }

    @Override
    public Reservation findById(int id) {
        return reservations.stream()
                .filter(r -> r.getId() == id)
                .findFirst()
                .orElse(null);
    }
}

