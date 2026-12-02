package com.av.decorator;

import com.av.model.Circuit;

public class ExcursionDecorator extends CircuitDecorator {

    private static final double PRIX_EXCURSION = 80.0;

    public ExcursionDecorator(Circuit circuit) {
        super(circuit);
    }

    @Override
    public double getPrix() {
        return super.getPrix() + PRIX_EXCURSION;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Excursion";
    }
}

