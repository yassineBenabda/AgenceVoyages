package com.av.strategy;

public class  SaisonNormaleStrategy implements TarificationStrategy {

    @Override
    public double calculerPrix(double prixBase) {
        return prixBase;
    }
}