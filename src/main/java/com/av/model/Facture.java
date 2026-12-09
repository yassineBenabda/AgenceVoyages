
package com.av.model;

import java.time.LocalDate;

public class Facture {

    private int id;
    private Reservation reservation;
    private double prixUnitaire;
    private double total;
    private LocalDate dateFacture;

    public Facture(int id,
                   Reservation reservation,
                   double prixUnitaire, double prixApresSaison) {

        if (id <= 0 || reservation == null
                || prixUnitaire < 0) {
            throw new IllegalArgumentException(
                    "Informations de facture invalides."
            );
        }

        this.id = id;
        this.reservation = reservation;
        this.prixUnitaire = prixUnitaire;

        this.total = prixUnitaire *
                reservation.getNombreParticipants();

        this.dateFacture = LocalDate.now();
    }

    public int getId() {
        return id;
    }

    public Reservation getReservation() {
        return reservation;
    }

    public double getPrixUnitaire() {
        return prixUnitaire;
    }

    public double getTotal() {
        return total;
    }

    public LocalDate getDateFacture() {
        return dateFacture;
    }

    public String getPrixAvantSaison() {
    }
}
