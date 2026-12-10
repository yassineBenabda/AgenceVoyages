package com.av;

import com.av.decorator.ExcursionDecorator;
import com.av.decorator.GuideDecorator;
import com.av.decorator.RepasDecorator;
import com.av.factory.CircuitAventureCreator;
import com.av.factory.CircuitCreator;
import com.av.factory.CircuitCulturelCreator;
import com.av.model.Circuit;
import com.av.model.Client;
import com.av.model.Facture;
import com.av.model.Reservation;
import com.av.repository.InMemoryCircuitRepository;
import com.av.repository.InMemoryClientRepository;
import com.av.repository.InMemoryReservationRepository;
import com.av.service.CircuitService;
import com.av.service.ClientService;
import com.av.service.FacturationService;
import com.av.service.ReservationService;
import com.av.service.TarificationService;
import com.av.strategy.BasseSaisonStrategy;
import com.av.strategy.HauteSaisonStrategy;
import com.av.strategy.SaisonNormaleStrategy;

public class Main {

    public static void main(String[] args) {

        // ==========================================
        // 1. INITIALISATION DES REPOSITORIES
        // ==========================================
        InMemoryCircuitRepository circuitRepository =
                new InMemoryCircuitRepository();

        InMemoryClientRepository clientRepository =
                new InMemoryClientRepository();

        InMemoryReservationRepository reservationRepository =
                new InMemoryReservationRepository();

        // ==========================================
        // 2. INITIALISATION DES SERVICES
        // ==========================================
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

        // ==========================================
        // 3. CREATION DES CIRCUITS (FACTORY METHOD)
        // ==========================================
        CircuitCreator culturelFactory = new CircuitCulturelCreator();
        CircuitCreator aventureFactory = new CircuitAventureCreator();

        Circuit circuit1 = culturelFactory.creerCircuit(
                1, "Découverte de Djerba", "Djerba", 5, 800.0);

        Circuit circuit2 = aventureFactory.creerCircuit(
                2, "Aventure au Sahara", "Sahara", 3, 600.0);

        // ==========================================
        // 4. AJOUT DES CIRCUITS
        // ==========================================
        circuitService.ajouterCircuit(circuit1);
        circuitService.ajouterCircuit(circuit2);

        // ==========================================
        // 5. AJOUT DES CLIENTS
        // ==========================================
        clientService.ajouterClient(
                new Client(1, "Ahmed Ben Ali", "ahmed@gmail.com"));

        clientService.ajouterClient(
                new Client(2, "Sami Trabelsi", "sami@gmail.com"));

        // ==========================================
        // 6. EFFECTUER LES RESERVATIONS
        // ==========================================
        reservationService.effectuerReservation(1, 1, 1, 2);
        reservationService.effectuerReservation(2, 2, 2, 1);

        // ==========================================
        // 7. AFFICHER LES CIRCUITS
        // ==========================================
        System.out.println("\n===== LISTE DES CIRCUITS =====");
        circuitService.afficherCircuits();

        // ==========================================
        // 8. AFFICHER LES CLIENTS
        // ==========================================
        System.out.println("\n===== LISTE DES CLIENTS =====");
        clientService.afficherClients();

        // ==========================================
        // 9. AFFICHER LES RESERVATIONS
        // ==========================================
        System.out.println("\n===== LISTE DES RESERVATIONS =====");
        reservationService.afficherReservations();

        // ==========================================
        // 10. DECORATOR : AJOUTER DES OPTIONS
        // ==========================================
        System.out.println("\n===== OPTIONS DU CIRCUIT =====");

        Circuit circuitAvecOptions = new GuideDecorator(circuit1);
        circuitAvecOptions = new RepasDecorator(circuitAvecOptions);
        circuitAvecOptions = new ExcursionDecorator(circuitAvecOptions);

        System.out.println("Circuit : " + circuitAvecOptions.getDescription());
        System.out.println("Prix de base : " + circuitAvecOptions.getPrixBase() + " DT");
        System.out.println("Prix avec options : " + circuitAvecOptions.getPrix() + " DT");

        // ==========================================
        // 11. STRATEGY : TARIFICATION SAISONNIERE
        // ==========================================
        System.out.println("\n===== TARIFICATION =====");

        double prixBase = circuit1.getPrixBase();

        TarificationService tarificationService =
                new TarificationService(new HauteSaisonStrategy());

        System.out.println("Haute saison : "
                + tarificationService.calculerPrix(prixBase) + " DT");

        tarificationService.setStrategie(new BasseSaisonStrategy());
        System.out.println("Basse saison : "
                + tarificationService.calculerPrix(prixBase) + " DT");

        tarificationService.setStrategie(new SaisonNormaleStrategy());
        System.out.println("Saison normale : "
                + tarificationService.calculerPrix(prixBase) + " DT");

        // ==========================================
        // 12. FACTURATION
        // ==========================================
        System.out.println("\n===== FACTURE =====");

        // La facture est calculée en haute saison
        tarificationService.setStrategie(new HauteSaisonStrategy());

        FacturationService facturationService =
                new FacturationService(tarificationService);

        Reservation reservation =
                reservationService.rechercherReservation(1);

        Circuit circuitFacture = new GuideDecorator(reservation.getCircuit());
        circuitFacture = new RepasDecorator(circuitFacture);
        circuitFacture = new ExcursionDecorator(circuitFacture);

        Facture facture = facturationService.genererFacture(
                1, reservation, circuitFacture);

        facturationService.afficherFacture(facture);

        // ==========================================
        // FIN
        // ==========================================
        System.out.println("\n===== FIN DU PROGRAMME =====");
    }
}