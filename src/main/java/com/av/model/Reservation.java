package com.av.model;

import java.time.LocalDate;

public class Reservation {

    private int id;
    private Client client;
    private Circuit circuit;
    private int nombreParticipants;
    private LocalDate dateReservation;

    public Reservation(int id, Client client,
                       Circuit circuit,
                       int nombreParticipants,
                       LocalDate dateReservation) {

        if (id <= 0 || nombreParticipants <= 0) {
            throw new IllegalArgumentException(
                    "ID ou nombre de participants invalide."
            );
        }

        if (client == null || circuit == null
                || dateReservation == null) {
            throw new IllegalArgumentException(
                    "Informations de réservation obligatoires."
            );
        }

        this.id = id;
        this.client = client;
        this.circuit = circuit;
        this.nombreParticipants = nombreParticipants;
        this.dateReservation = dateReservation;
    }

    public int getId() {
        return id;
    }

    public Client getClient() {
        return client;
    }

    public Circuit getCircuit() {
        return circuit;
    }

    public int getNombreParticipants() {
        return nombreParticipants;
    }

    public LocalDate getDateReservation() {
        return dateReservation;
    }

    @Override
    public String toString() {
        return "Réservation N° : " + id +
                "\nClient : " + client.getNom() +
                "\nCircuit : " + circuit.getNom() +
                "\nParticipants : " + nombreParticipants +
                "\nDate : " + dateReservation;
    }
}

