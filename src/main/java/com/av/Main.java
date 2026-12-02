package com.av;

import com.av.model.*;
import com.av.repository.*;
import com.av.service.*;
import com.av.factory.*;

public class Main {

    public static void main(String[] args) {

        // 1. Repositories
        CircuitRepository circuitRepository =
                new InMemoryCircuitRepository();

        ClientRepository clientRepository =
                new InMemoryClientRepository();

        // 2. Services
        CircuitService circuitService =
                new CircuitService(circuitRepository);

        ClientService clientService =
                new ClientService(clientRepository);

        // 3. Factories
        CircuitCreator culturelFactory =
                new CircuitCulturelCreator();

        CircuitCreator aventureFactory =
                new CircuitAventureCreator();

        // 4. Create circuits using Factory Method
        Circuit circuit1 = culturelFactory.creerCircuit(
                1, "Découverte de Djerba",
                "Djerba", 5, 800.0
        );

        Circuit circuit2 = aventureFactory.creerCircuit(
                2, "Aventure au Sahara",
                "Douz", 3, 600.0
        );

        // 5. Add circuits
        circuitService.ajouterCircuit(circuit1);
        circuitService.ajouterCircuit(circuit2);

        // 6. Create clients
        Client client1 = new Client(
                1, "Ahmed Ben Ali", "ahmed@gmail.com"
        );

        Client client2 = new Client(
                2, "Mohamed Ali", "mohamed@gmail.com"
        );

        // 7. Add clients
        clientService.ajouterClient(client1);
        clientService.ajouterClient(client2);

        // 8. Display circuits
        System.out.println("\n===== LISTE DES CIRCUITS =====");

        for (Circuit circuit : circuitService.afficherCircuits()) {
            System.out.println("----------------------");
            System.out.println(circuit);
        }

        // 9. Display clients
        System.out.println("\n===== LISTE DES CLIENTS =====");

        for (Client client : clientService.afficherClients()) {
            System.out.println("----------------------");
            System.out.println(client);
        }
    }
}
