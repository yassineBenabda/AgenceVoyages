package com.av.model;

public class Client {

    private int id;
    private String nom;
    private String email;

    public Client(int id, String nom, String email) {

        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide.");
        }

        if (nom == null || nom.isBlank()
                || email == null || email.isBlank()) {
            throw new IllegalArgumentException(
                    "Nom et email obligatoires."
            );
        }

        this.id = id;
        this.nom = nom;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "ID : " + id +
                "\nNom : " + nom +
                "\nEmail : " + email;
    }
}
