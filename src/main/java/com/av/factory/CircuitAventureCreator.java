package com.av.factory;

import com.av.model.Circuit;
import com.av.model.CircuitAventure;

public class CircuitAventureCreator extends CircuitCreator {

    @Override
    public Circuit creerCircuit(
            int id,
            String nom,
            String destination,
            int duree,
            double prixBase
    ) {
        return new CircuitAventure(
                id, nom, destination, duree, prixBase
        );
    }
}
