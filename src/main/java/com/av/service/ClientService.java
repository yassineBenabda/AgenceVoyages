package com.av.service;

import com.av.model.Client;
import com.av.repository.ClientRepository;

import java.util.List;

public class ClientService {

    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public void ajouterClient(Client client) {

        if (client == null) {
            throw new IllegalArgumentException(
                    "Le client ne peut pas être null."
            );
        }

        if (clientRepository.findById(client.getId()) != null) {
            throw new IllegalArgumentException(
                    "Un client avec cet ID existe déjà."
            );
        }

        clientRepository.ajouter(client);

        System.out.println("Client ajouté avec succès !");
    }

    public List<Client> afficherClients() {
        return clientRepository.findAll();
    }

    public Client rechercherClient(int id) {
        return clientRepository.findById(id);
    }
}
