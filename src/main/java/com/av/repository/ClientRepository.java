package com.av.repository;

import com.av.model.Client;
import java.util.List;

public interface ClientRepository {

    void ajouter(Client client);

    List<Client> findAll();

    Client findById(int id);
}
