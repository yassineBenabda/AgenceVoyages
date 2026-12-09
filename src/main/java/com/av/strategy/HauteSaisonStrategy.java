package com.av.strategy;

public class HauteSaisonStrategy implements TarificationStrategy {

    @Override
    public double calculerPrix(double prixBase) {
        return prixBase * 1.30;
    }
}