package com.av.repository;

import com.av.model.Reservation;
import java.util.List;

public interface ReservationRepository {

    void ajouter(Reservation reservation);

    List<Reservation> findAll();

    Reservation findById(int id);
}

