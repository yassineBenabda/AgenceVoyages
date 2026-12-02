package com.av.factory;

import com.av.model.Circuit;

public abstract class CircuitCreator {

    public abstract Circuit creerCircuit(
            int id,
            String nom,
            String destination,
            int duree,
            double prixBase
    );
}
