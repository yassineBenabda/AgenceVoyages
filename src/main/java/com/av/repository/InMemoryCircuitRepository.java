package com.av.repository;

import com.av.model.Circuit;

import java.util.ArrayList;
import java.util.List;

public class InMemoryCircuitRepository implements CircuitRepository {

    private final List<Circuit> circuits = new ArrayList<>();

    @Override
    public void ajouter(Circuit circuit) {
        circuits.add(circuit);
    }

    @Override
    public List<Circuit> findAll() {
        return new ArrayList<>(circuits);
    }

    @Override
    public Circuit findById(int id) {
        return circuits.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);
    }
}