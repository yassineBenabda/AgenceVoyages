package com.av.repository;

import com.av.model.Circuit;
import java.util.List;

public interface CircuitRepository {

    void ajouter(Circuit circuit);

    List<Circuit> findAll();

    Circuit findById(int id);
}

