package com.av.decorator;

import com.av.model.Circuit;

public abstract class CircuitDecorator extends Circuit {

    protected final Circuit circuit;

    public CircuitDecorator(Circuit circuit) {

        super(
                circuit.getId(),
                circuit.getNom(),
                circuit.getDestination(),
                circuit.getDuree(),
                circuit.getPrixBase()
        );

        this.circuit = circuit;
    }

    @Override
    public double getPrix() {
        return circuit.getPrix();
    }

    @Override
    public String getDescription() {
        return circuit.getDescription();
    }

    @Override
    public String getType() {
        return circuit.getType();
    }
}
