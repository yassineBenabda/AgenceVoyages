package com.av;

import com.av.model.Circuit;
import com.av.model.Client;

import com.av.factory.CircuitCreator;
import com.av.factory.CircuitCulturelCreator;
import com.av.factory.CircuitAventureCreator;

import com.av.repository.InMemoryCircuitRepository;
import com.av.repository.InMemoryClientRepository;
import com.av.repository.InMemoryReservationRepository;

import com.av.service.CircuitService;
import com.av.service.ClientService;
import com.av.service.ReservationService;

import com.av.console.ClientConsole;
import com.av.console.AdminConsole;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // 1. Création des repositories
        InMemoryCircuitRepository circuitRepository =
                new InMemoryCircuitRepository();

        InMemoryClientRepository clientRepository =
                new InMemoryClientRepository();

        InMemoryReservationRepository reservationRepository =
                new InMemoryReservationRepository();

        // 2. Création des services
        CircuitService circuitService =
                new CircuitService(circuitRepository);

        ClientService clientService =
                new ClientService(clientRepository);

        ReservationService reservationService =
                new ReservationService(
                        reservationRepository,
                        clientRepository,
                        circuitRepository
                );

        // 3. Création des circuits
        CircuitCreator culturelCreator =
                new CircuitCulturelCreator();

        CircuitCreator aventureCreator =
                new CircuitAventureCreator();

        Circuit circuit1 = culturelCreator.creerCircuit(
                1, "Découverte de Djerba", "Djerba", 5, 800.0
        );

        Circuit circuit2 = aventureCreator.creerCircuit(
                2, "Aventure au Sahara", "Sahara", 3, 600.0
        );

        circuitService.ajouterCircuit(circuit1);
        circuitService.ajouterCircuit(circuit2);

        // 4. Création de quelques clients
        Client client1 = new Client(
                1, "Ahmed Ben Ali", "ahmed@gmail.com"
        );

        Client client2 = new Client(
                2, "Sami Trabelsi", "sami@gmail.com"
        );

        clientService.ajouterClient(client1);
        clientService.ajouterClient(client2);

        // 5. Création des consoles
        ClientConsole clientConsole = new ClientConsole(
                circuitService,
                reservationService,
                scanner
        );

        AdminConsole adminConsole = new AdminConsole(
                circuitService,
                clientService,
                reservationService,
                scanner
        );

        // 6. Menu principal
        int choix;

        do {
            System.out.println("\n========== AGENCE DE VOYAGES ==========");
            System.out.println("1. Espace Client");
            System.out.println("2. Espace Administrateur");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");

            try {
                choix = Integer.parseInt(scanner.nextLine());

                switch (choix) {
                    case 1:
                        clientConsole.afficherMenu();
                        break;

                    case 2:
                        adminConsole.afficherMenu();
                        break;

                    case 0:
                        System.out.println("Au revoir !");
                        break;

                    default:
                        System.out.println("Choix invalide !");
                }

            } catch (NumberFormatException e) {
                choix = -1;
                System.out.println("Veuillez saisir un nombre valide.");
            }

        } while (choix != 0);

        scanner.close();
    }
}