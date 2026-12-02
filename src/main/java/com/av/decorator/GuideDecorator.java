package com.av.decorator;

import com.av.model.Circuit;

public class GuideDecorator extends CircuitDecorator {

    private static final double PRIX_GUIDE = 100.0;

    public GuideDecorator(Circuit circuit) {
        super(circuit);
    }

    @Override
    public double getPrix() {
        return super.getPrix() + PRIX_GUIDE;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Guide";
    }
}
