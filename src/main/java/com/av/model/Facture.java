
package com.av.model;

import java.time.LocalDate;

public class Facture {

    private int id;
    private Reservation reservation;

    private double prixAvantSaison;
    private double prixUnitaire;
    private double total;

    private LocalDate dateFacture;

    public Facture(int id,
                   Reservation reservation,
                   double prixAvantSaison,
                   double prixUnitaire) {

        if (id <= 0 || reservation == null
                || prixAvantSaison < 0
                || prixUnitaire < 0) {

            throw new IllegalArgumentException(
                    "Informations de facture invalides."
            );
        }

        this.id = id;
        this.reservation = reservation;
        this.prixAvantSaison = prixAvantSaison;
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

    public double getPrixAvantSaison() {
        return prixAvantSaison;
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
}
