package org.example;

public class Produit {
    private String nom;
    private int quantite;

    public Produit(String nom, int quantite) {
        if (quantite<0){
            throw new IllegalArgumentException("Quantité invalide : " + quantite);
        }
        this.nom = nom;
        this.quantite = quantite;
    }

    public String getNom() { return nom; }
    public int getQuantite() { return quantite; }

    public void vendre(int nombre) {
        if (nombre <= 0 || nombre > quantite) {
            throw new IllegalArgumentException("Quantité invalide : " + nombre);
        }
        quantite = quantite - nombre;
    }
}


