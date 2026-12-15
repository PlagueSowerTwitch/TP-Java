/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionMagasin;
import java.util.ArrayList;
/**
 *
 * @author Fred
 */
public class Panier {

    private ArrayList<Produit> produits;

    public Panier() {
        produits = new ArrayList<>();
    }

    public void ajouterProduit(Produit produit) {
        produits.add(produit);
        System.out.println(produit.getNom() + " ajouté au panier !");
    }

    public void supprimerProduit(Produit produit) {
        if (produits.remove(produit)) {
            System.out.println(produit.getNom() + " supprimé du panier !");
        } else {
            System.out.println("Produit introuvable dans le panier.");
        }
    }

    public void afficherPanier() {

        if (produits.isEmpty()) {
            System.out.println("Votre panier est vide.");
            return;
        }

        System.out.println("Contenu du panier");

        for (Produit produit : produits) {
            System.out.println(
                produit.getNom() + " - " +
                produit.getPrix() + " euros"
            );
        }

        System.out.println("Total : " + calculerTotal() + " euros");
    }

    // Calculer le montant total
    public double calculerTotal() {

        double total = 0;

        for (Produit produit : produits) {
            total += produit.getPrix();
        }

        return total;
    }

    public ArrayList<Produit> getProduits() {
        return new ArrayList<>(produits);
    }

    public void viderPanier() {
        produits.clear();
    }
}