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
public class Magasin {

    private ArrayList<Produit> produits;

    public Magasin() {
        produits = new ArrayList<>();
    }

    public void ajouterProduit(Produit produit) {
        produits.add(produit);
    }

    public void afficherProduitsDisponibles() {

        System.out.println("\n===== PRODUITS DISPONIBLES =====");

        for (Produit produit : produits) {

            if (produit.getQuantite() > 0) {

                produit.afficherDetails();
                System.out.println("----------------------");
            }
        }
    }

    public Produit trouverProduitParNom(String nom) {

        for (Produit produit : produits) {

            if (produit.getNom().equalsIgnoreCase(nom)) {
                return produit;
            }
        }

        return null;
    }
}