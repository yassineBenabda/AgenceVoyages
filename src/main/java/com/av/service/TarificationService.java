package com.av.service;

import com.av.strategy.TarificationStrategy;

public class TarificationService {

    private TarificationStrategy strategie;

    public TarificationService(TarificationStrategy strategie) {
        this.strategie = strategie;
    }

    public void setStrategie(TarificationStrategy strategie) {
        this.strategie = strategie;
    }

    public double calculerPrix(double prixBase) {
        return strategie.calculerPrix(prixBase);
    }
}