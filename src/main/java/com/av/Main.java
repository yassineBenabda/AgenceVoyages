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

        ReservationRepository reservationRepository =
                new InMemoryReservationRepository();

        // 2. Services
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

        // 3. Factories
        CircuitCreator culturelFactory =
                new CircuitCulturelCreator();

        CircuitCreator aventureFactory =
                new CircuitAventureCreator();

        // 4. Create circuits
        Circuit circuit1 = culturelFactory.creerCircuit(
                1, "Découverte de Djerba",
                "Djerba", 5, 800.0
        );

        Circuit circuit2 = aventureFactory.creerCircuit(
                2, "Aventure au Sahara",
                "Douz", 3, 600.0
        );

        // 5. Save circuits
        circuitService.ajouterCircuit(circuit1);
        circuitService.ajouterCircuit(circuit2);

        // 6. Create clients
        Client client1 = new Client(
                1, "Ahmed Ben Ali",
                "ahmed@gmail.com"
        );

        Client client2 = new Client(
                2, "Mohamed Ali",
                "mohamed@gmail.com"
        );

        // 7. Save clients
        clientService.ajouterClient(client1);
        clientService.ajouterClient(client2);

        // 8. Make reservations
        System.out.println("\n===== RESERVATIONS =====");

        reservationService.effectuerReservation(
                1, 1, 1, 2
        );

        reservationService.effectuerReservation(
                2, 2, 2, 3
        );

        // 9. Display reservations
        System.out.println("\n===== LISTE DES RESERVATIONS =====");

        for (Reservation reservation :
                reservationService.afficherReservations()) {

            System.out.println("----------------------");
            System.out.println(reservation);
        }
    }
}
