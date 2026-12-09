package com.av.strategy;

public class BasseSaisonStrategy implements TarificationStrategy {

    @Override
    public double calculerPrix(double prixBase) {
        return prixBase * 0.85;
    }
}