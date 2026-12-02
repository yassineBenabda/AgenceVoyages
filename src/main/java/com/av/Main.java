package com.av;

import com.av.model.*;
import com.av.repository.*;
import com.av.service.*;

public class Main {

    public static void main(String[] args) {

        // 1. Création des repositories
        CircuitRepository circuitRepository =
                new InMemoryCircuitRepository();

        ClientRepository clientRepository =
                new InMemoryClientRepository();

        // 2. Création des services
        CircuitService circuitService =
                new CircuitService(circuitRepository);

        ClientService clientService =
                new ClientService(clientRepository);

        // 3. Création des circuits
        Circuit circuit1 = new CircuitCulturel(
                1, "Découverte de Djerba",
                "Djerba", 5, 800.0
        );

        Circuit circuit2 = new CircuitAventure(
                2, "Aventure au Sahara",
                "Douz", 3, 600.0
        );

        // 4. Ajout des circuits
        circuitService.ajouterCircuit(circuit1);
        circuitService.ajouterCircuit(circuit2);

        // 5. Création des clients
        Client client1 = new Client(
                1, "Ahmed Ben Ali",
                "ahmed@gmail.com"
        );

        Client client2 = new Client(
                2, "Mohamed Ali",
                "mohamed@gmail.com"
        );

        // 6. Ajout des clients
        clientService.ajouterClient(client1);
        clientService.ajouterClient(client2);

        // 7. Affichage des circuits
        System.out.println("\n===== LISTE DES CIRCUITS =====");

        for (Circuit circuit : circuitService.afficherCircuits()) {
            System.out.println("----------------------");
            System.out.println(circuit);
        }

        // 8. Affichage des clients
        System.out.println("\n===== LISTE DES CLIENTS =====");

        for (Client client : clientService.afficherClients()) {
            System.out.println("----------------------");
            System.out.println(client);
        }

        // 9. Recherche d'un circuit
        System.out.println("\n===== RECHERCHE CIRCUIT =====");

        Circuit resultat = circuitService.rechercherCircuit(1);

        if (resultat != null) {
            System.out.println(resultat);
        } else {
            System.out.println("Circuit introuvable.");
        }
    }
}