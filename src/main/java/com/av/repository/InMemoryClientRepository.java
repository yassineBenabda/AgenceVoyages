package com.av.repository;

import com.av.model.Client;

import java.util.ArrayList;
import java.util.List;

public class InMemoryClientRepository implements ClientRepository {

    private final List<Client> clients = new ArrayList<>();

    @Override
    public void ajouter(Client client) {
        clients.add(client);
    }

    @Override
    public List<Client> findAll() {
        return new ArrayList<>(clients);
    }

    @Override
    public Client findById(int id) {
        return clients.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);
    }
}