package org.example;

public class Produit {
    private String nom;
    private int quantite;
    private double prix;

    public Produit(String nom, int quantite, double prix) {
        if (quantite < 0) {
            throw new IllegalArgumentException("Quantité invalide : " + quantite);
        }
        this.nom = nom;
        this.quantite = quantite;
        this.prix = prix;
    }

    public String getNom() {
        return nom;
    }

    public int getQuantite() {
        return quantite;
    }

    public double getPrix() {
        return prix;
    }

    public void vendre(int nombre) {
        if (nombre <= 0 || nombre > quantite) {
            throw new IllegalArgumentException("Quantité invalide : " + nombre);
        }
        quantite = quantite - nombre;
    }
}


