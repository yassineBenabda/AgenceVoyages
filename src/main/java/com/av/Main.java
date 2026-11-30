package com.av;

import com.av.model.*;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        // Création des circuits
        Circuit circuit1 = new CircuitCulturel(
                1,
                "Découverte de Djerba",
                "Djerba",
                5,
                800.0
        );

        Circuit circuit2 = new CircuitAventure(
                2,
                "Aventure au Sahara",
                "Douz",
                3,
                600.0
        );

        // Création du client
        Client client = new Client(
                1,
                "Ahmed Ben Ali",
                "ahmed@gmail.com"
        );

        // Création de la réservation
        Reservation reservation = new Reservation(
                1,
                client,
                circuit1,
                2,
                LocalDate.now()
        );

        // Affichage
        System.out.println("===== CIRCUITS =====");

        System.out.println(circuit1);
        System.out.println("-------------------");
        System.out.println(circuit2);

        System.out.println("\n===== CLIENT =====");
        System.out.println(client);

        System.out.println("\n===== RESERVATION =====");
        System.out.println(reservation);
    }
}
