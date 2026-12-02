package com.av.decorator;

import com.av.model.Circuit;

public class RepasDecorator extends CircuitDecorator {

    private static final double PRIX_REPAS = 50.0;

    public RepasDecorator(Circuit circuit) {
        super(circuit);
    }

    @Override
    public double getPrix() {
        return super.getPrix() + PRIX_REPAS;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Repas";
    }
}
