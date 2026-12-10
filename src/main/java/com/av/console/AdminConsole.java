
package com.av.console;

import com.av.model.Circuit;
import com.av.model.Client;

import com.av.factory.CircuitCreator;
import com.av.factory.CircuitCulturelCreator;
import com.av.factory.CircuitAventureCreator;

import com.av.service.CircuitService;
import com.av.service.ClientService;
import com.av.service.ReservationService;

import java.util.Scanner;

public class AdminConsole {

    private final CircuitService circuitService;
    private final ClientService clientService;
    private final ReservationService reservationService;
    private final Scanner scanner;

    public AdminConsole(
            CircuitService circuitService,
            ClientService clientService,
            ReservationService reservationService,
            Scanner scanner) {

        this.circuitService = circuitService;
        this.clientService = clientService;
        this.reservationService = reservationService;
        this.scanner = scanner;
    }

    public void afficherMenu() {

        int choix;

        do {
            System.out.println("\n===== ESPACE ADMINISTRATEUR =====");

            System.out.println("1. Afficher les circuits");
            System.out.println("2. Ajouter un circuit");
            System.out.println("3. Afficher les clients");
            System.out.println("4. Ajouter un client");
            System.out.println("5. Afficher les reservations");
            System.out.println("0. Retour au menu principal");

            choix = lireEntier("Votre choix : ");

            switch (choix) {

                case 1:
                    circuitService.afficherCircuits();
                    break;

                case 2:
                    ajouterCircuit();
                    break;

                case 3:
                    clientService.afficherClients();
                    break;

                case 4:
                    ajouterClient();
                    break;

                case 5:
                    reservationService.afficherReservations();
                    break;

                case 0:
                    System.out.println("Deconnexion administrateur.");
                    break;

                default:
                    System.out.println("Choix invalide !");
            }

        } while (choix != 0);
    }

    private void ajouterCircuit() {

        System.out.println("\n===== AJOUTER UN CIRCUIT =====");

        int id = lireEntier("ID : ");

        System.out.print("Nom : ");
        String nom = scanner.nextLine();

        System.out.print("Destination : ");
        String destination = scanner.nextLine();

        int duree = lireEntier("Duree en jours : ");

        double prix = lireDouble("Prix de base : ");

        System.out.println("1. Circuit culturel");
        System.out.println("2. Circuit aventure");

        int type = lireEntier("Type : ");

        CircuitCreator factory;

        if (type == 1) {
            factory = new CircuitCulturelCreator();

        } else if (type == 2) {
            factory = new CircuitAventureCreator();

        } else {
            System.out.println("Type invalide !");
            return;
        }

        try {

            Circuit circuit = factory.creerCircuit(
                    id,
                    nom,
                    destination,
                    duree,
                    prix
            );

            circuitService.ajouterCircuit(circuit);

            System.out.println("Circuit ajoute avec succes !");

        } catch (IllegalArgumentException e) {

            System.out.println("Erreur : " + e.getMessage());
        }
    }

    private void ajouterClient() {

        System.out.println("\n===== AJOUTER UN CLIENT =====");

        int id = lireEntier("ID client : ");

        System.out.print("Nom : ");
        String nom = scanner.nextLine();

        System.out.print("Email : ");
        String email = scanner.nextLine();

        try {

            Client client = new Client(id, nom, email);

            clientService.ajouterClient(client);

            System.out.println("Client ajoute avec succes !");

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

    private double lireDouble(String message) {

        while (true) {
            System.out.print(message);

            try {
                return Double.parseDouble(
                        scanner.nextLine().replace(',', '.')
                );
            } catch (NumberFormatException e) {
                System.out.println("Veuillez saisir un prix valide.");
            }
        }
    }
}
