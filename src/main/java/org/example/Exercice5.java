package org.example;
import java.util.ArrayList;
import java.util.List;
public class Exercice5 {
    public static void main(String[] args){
        // 1. créer un produit "Savon" avec un stock de 10
        Produit savon= new Produit("Savon", 10, 2.5);
        // 2. en vendre 3
        savon.vendre(3);
        // 3. afficher le stock
        System.out.println("Stock:"+savon.getQuantite());
        // 4. essayer d'en vendre 20 avec try / catch
        try {
            savon.vendre(20);
        }catch (IllegalArgumentException e){
            System.out.println("Erreur:"+ e.getMessage());
        }
        //    et afficher e.getMessage()
        try {
            Produit sucre = new Produit("Sucre", -2,2.5);
        }catch (IllegalArgumentException e){
            System.out.println("Erreur:"+ e.getMessage());
        }
        Produit huile = new Produit("Huile", 5,4.0);
        List<Produit> produits = new ArrayList<>();
        produits.add(savon);
        produits.add(huile);
        double total= 0;
        for (Produit p : produits) {
            total+= p.getQuantite()* p.getPrix();
            System.out.println("Liste: " + p.getNom() + ":" + p.getQuantite()+":"+total);
        }
        System.out.println("Total:" +total);
    }
}
