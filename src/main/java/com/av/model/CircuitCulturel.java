package com.av.model;

public class CircuitCulturel extends Circuit {

    public CircuitCulturel(int id, String nom,
                           String destination,
                           int duree, double prixBase) {

        super(id, nom, destination, duree, prixBase);
    }

    @Override
    public String getType() {
        return "Culturel";
    }
}

