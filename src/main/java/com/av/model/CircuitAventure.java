package com.av.model;

public class CircuitAventure extends Circuit {

    public CircuitAventure(int id, String nom,
                           String destination,
                           int duree, double prixBase) {

        super(id, nom, destination, duree, prixBase);
    }

    @Override
    public String getType() {
        return "Aventure";
    }
}
