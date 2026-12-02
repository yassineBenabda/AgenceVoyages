package com.av.service;

import com.av.model.Circuit;
import com.av.repository.CircuitRepository;

import java.util.List;

public class CircuitService {

    private final CircuitRepository circuitRepository;

    public CircuitService(CircuitRepository circuitRepository) {
        this.circuitRepository = circuitRepository;
    }

    public void ajouterCircuit(Circuit circuit) {

        if (circuit == null) {
            throw new IllegalArgumentException(
                    "Le circuit ne peut pas être null."
            );
        }

        if (circuitRepository.findById(circuit.getId()) != null) {
            throw new IllegalArgumentException(
                    "Un circuit avec cet ID existe déjà."
            );
        }

        circuitRepository.ajouter(circuit);

        System.out.println("Circuit ajouté avec succès !");
    }

    public List<Circuit> afficherCircuits() {
        return circuitRepository.findAll();
    }

    public Circuit rechercherCircuit(int id) {
        return circuitRepository.findById(id);
    }
}