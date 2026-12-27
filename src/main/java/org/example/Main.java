//package org.example;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.awt.*;
//
//public class Main {
//    public static void main(String[] args) {
//        String produit = "Savon";
//        int quantiteSavon = 10;
//        double prixsavon = 1.5;
//        boolean disponible = true;
//        System.out.println("Produit: " + produit);
//        System.out.println("Disponible:" + disponible);
//        System.out.println("Valeur du stock:" + quantiteSavon * prixsavon);
//        quantiteSavon = quantiteSavon - 3;
//        System.out.println("Nouvelle quantité:" + quantiteSavon);
//        System.out.println("Nouvelle valeur:" + quantiteSavon * prixsavon);
//        String produitsucre = "Sucre";
//        int quantiteSucre = 4;
//        double prixSucre = 2.0;
//        System.out.println("La valeur totale du Savon et du Sucre:" + (quantiteSavon * prixsavon + quantiteSucre * prixSucre));
//        if (quantiteSucre == 0) {
//            System.out.println("Rupture de Sucre");
//        } else if (quantiteSucre < 5) {
//            System.out.println("Stock de Sucre faible");
//        } else {
//            System.out.println("Stock de Sucre Suffisant");
//        }
//        for (int i = 1; i <= 5; i++) {
//            System.out.println("Vente numéro" + i);
//        }
//        for (int i = 1; i <= 10; i++) {
//            System.out.println("7*" + i + "=" + 7 * i);
//        }
//        int stock = 3;
//        while (stock > 0) {
//            System.out.println("Vente, il reste" + (stock - 1));
//            stock--;
//        }
//        Produit savon = new Produit();
//        savon.nom = "savon";
//        savon.quantite = 10;
//        System.out.println(savon.nom + ":" + savon.quantite);
//        Produit Sucre = new Produit();
//        Sucre.nom = "Sucre";
//        Sucre.quantite = 4;
//        System.out.println(Sucre.nom + ":" + Sucre.quantite);
//        savon.vendre(3);
//        System.out.println("Après la vente:" + savon.quantite);
//        List<Produit> produits = new ArrayList<>();
//        produits.add(savon);
//        produits.add(Sucre);
//        for (Produit p : produits) {
//            System.out.println("Liste: " + p.nom + ":" + p.quantite);
//        }
//        String saisie = "10";
//        try {
//            int nombre = Integer.parseInt(saisie);
//            System.out.println("Nombre saisie:" + nombre);
//        } catch (NumberFormatException e) {
//            System.out.println("Veuillez entrer un nombre");
//        }
//    }
//}
//
