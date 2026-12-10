
package com.av.console;

import com.av.service.CircuitService;
import com.av.service.ReservationService;

import java.util.Scanner;

public class ClientConsole {

    private final CircuitService circuitService;
    private final ReservationService reservationService;
    private final Scanner scanner;

    public ClientConsole(
            CircuitService circuitService,
            ReservationService reservationService,
            Scanner scanner) {

        this.circuitService = circuitService;
        this.reservationService = reservationService;
        this.scanner = scanner;
    }

    public void afficherMenu() {

        int choix;

        do {
            System.out.println("\n===== ESPACE CLIENT =====");
            System.out.println("1. Consulter les circuits");
            System.out.println("2. Effectuer une reservation");
            System.out.println("0. Retour au menu principal");

            choix = lireEntier("Votre choix : ");

            switch (choix) {

                case 1:
                    consulterCircuits();
                    break;

                case 2:
                    effectuerReservation();
                    break;

                case 0:
                    System.out.println("Au revoir !");
                    break;

                default:
                    System.out.println("Choix invalide !");
            }

        } while (choix != 0);
    }

    private void consulterCircuits() {

        System.out.println("\n===== CIRCUITS DISPONIBLES =====");

        circuitService.afficherCircuits();
    }

    private void effectuerReservation() {

        System.out.println("\n===== NOUVELLE RESERVATION =====");

        int reservationId =
                lireEntier("ID de reservation : ");

        int clientId =
                lireEntier("Votre ID client : ");

        int circuitId =
                lireEntier("ID du circuit : ");

        int participants =
                lireEntier("Nombre de participants : ");

        try {

            reservationService.effectuerReservation(
                    reservationId,
                    clientId,
                    circuitId,
                    participants
            );

        } catch (IllegalArgumentException e) {

            System.out.println("Erreur : " + e.getMessage());
        }
    }

    private int lireEntier(String message) {

        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Veuillez saisir un nombre valide.");
            }
        }
    }
}
