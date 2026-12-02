package com.av.factory;

import com.av.model.Circuit;
import com.av.model.CircuitCulturel;

public class CircuitCulturelCreator extends CircuitCreator {

    @Override
    public Circuit creerCircuit(
            int id,
            String nom,
            String destination,
            int duree,
            double prixBase
    ) {
        return new CircuitCulturel(
                id, nom, destination, duree, prixBase
        );
    }
}

