
package com.av.service;

import com.av.model.Facture;
import com.av.model.Reservation;
import com.av.model.Circuit;

public class FacturationService {

    private final TarificationService tarificationService;

    public FacturationService(
            TarificationService tarificationService) {

        this.tarificationService = tarificationService;
    }

    // Générer une facture
    public Facture genererFacture(
            int factureId,
            Reservation reservation,
            Circuit circuitAvecOptions) {

        if (reservation == null || circuitAvecOptions == null) {
            throw new IllegalArgumentException(
                    "Réservation ou circuit invalide."
            );
        }

        // Prix du circuit avec les options
        double prixAvantSaison = circuitAvecOptions.getPrix();

        // Application de la stratégie saisonnière
        double prixApresSaison =
                tarificationService.calculerPrix(prixAvantSaison);

        return new Facture(
                factureId,
                reservation,
                prixAvantSaison,
                prixApresSaison
        );
    }

    // Afficher une facture
    public void afficherFacture(Facture facture) {

        if (facture == null) {
            throw new IllegalArgumentException(
                    "Facture invalide."
            );
        }

        Reservation reservation = facture.getReservation();

        System.out.println("\n========== FACTURE ==========");

        System.out.println("Facture N° : " + facture.getId());

        System.out.println("Date : " + facture.getDateFacture());

        System.out.println("Client : "
                + reservation.getClient().getNom());

        System.out.println("Circuit : "
                + reservation.getCircuit().getNom());

        System.out.println("Participants : "
                + reservation.getNombreParticipants());

        System.out.println("-----------------------------");

        System.out.println("Prix avec options : "
                + facture.getPrixAvantSaison() + " DT");

        System.out.println("Prix après saison : "
                + facture.getPrixUnitaire() + " DT");

        System.out.println("Total à payer : "
                + facture.getTotal() + " DT");

        System.out.println("=============================");
    }
}
