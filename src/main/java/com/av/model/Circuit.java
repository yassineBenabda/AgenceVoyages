package com.av.model;

public abstract class Circuit {

    private int id;
    private String nom;
    private String destination;
    private int duree;
    private double prixBase;

    public Circuit(int id, String nom, String destination,
                   int duree, double prixBase) {

        if (id <= 0 || duree <= 0 || prixBase < 0) {
            throw new IllegalArgumentException(
                    "Identifiant, durée ou prix invalide."
            );
        }

        if (nom == null || nom.isBlank()
                || destination == null || destination.isBlank()) {
            throw new IllegalArgumentException(
                    "Le nom et la destination sont obligatoires."
            );
        }

        this.id = id;
        this.nom = nom;
        this.destination = destination;
        this.duree = duree;
        this.prixBase = prixBase;
    }

    public abstract String getType();

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getDestination() {
        return destination;
    }

    public int getDuree() {
        return duree;
    }

    public double getPrix() {
        return getPrixBase();
    }

    public String getDescription() {
        return getNom();
    }

    public double getPrixBase() {
        return prixBase;
    }

    @Override
    public String toString() {
        return "ID : " + id +
                "\nNom : " + nom +
                "\nDestination : " + destination +
                "\nDurée : " + duree + " jours" +
                "\nPrix de base : " + prixBase + " DT" +
                "\nType : " + getType();
    }
}
