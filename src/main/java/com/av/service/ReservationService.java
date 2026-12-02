package com.av.service;

import com.av.model.Client;
import com.av.model.Circuit;
import com.av.model.Reservation;

import com.av.repository.ClientRepository;
import com.av.repository.CircuitRepository;
import com.av.repository.ReservationRepository;

import java.time.LocalDate;
import java.util.List;

public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final ClientRepository clientRepository;
    private final CircuitRepository circuitRepository;

    public ReservationService(
            ReservationRepository reservationRepository,
            ClientRepository clientRepository,
            CircuitRepository circuitRepository) {

        this.reservationRepository = reservationRepository;
        this.clientRepository = clientRepository;
        this.circuitRepository = circuitRepository;
    }

    public void effectuerReservation(
            int reservationId,
            int clientId,
            int circuitId,
            int nombreParticipants) {

        // Check reservation ID
        if (reservationRepository.findById(reservationId) != null) {
            throw new IllegalArgumentException(
                    "Cette réservation existe déjà."
            );
        }

        // Search client
        Client client = clientRepository.findById(clientId);

        if (client == null) {
            throw new IllegalArgumentException(
                    "Client introuvable."
            );
        }

        // Search circuit
        Circuit circuit = circuitRepository.findById(circuitId);

        if (circuit == null) {
            throw new IllegalArgumentException(
                    "Circuit introuvable."
            );
        }

        // Validate participants
        if (nombreParticipants <= 0) {
            throw new IllegalArgumentException(
                    "Nombre de participants invalide."
            );
        }

        // Create reservation
        Reservation reservation = new Reservation(
                reservationId,
                client,
                circuit,
                nombreParticipants,
                LocalDate.now()
        );

        // Save reservation
        reservationRepository.ajouter(reservation);

        System.out.println("Réservation effectuée avec succès !");
    }

    public List<Reservation> afficherReservations() {
        return reservationRepository.findAll();
    }

    public Reservation rechercherReservation(int id) {
        return reservationRepository.findById(id);
    }
}
