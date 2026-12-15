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
public class Commande {

    private int idCommande;
    private Client client;
    private ArrayList<Produit> produitsCommandes;
    private double total;

    private static int compteur = 1;

    public Commande(Client client, ArrayList<Produit> produits) {

        this.idCommande = compteur++;
        this.client = client;
        this.produitsCommandes = new ArrayList<>(produits);

        this.total = 0;

        for (Produit produit : produitsCommandes) {
            total += produit.getPrix();
        }
    }

    public void afficherDetailsCommande() {

        System.out.println("\nDétail commande");

        System.out.println("Commande numéro : " + idCommande);

        System.out.println("\nInformations du client :");
        client.afficherDetails();

        System.out.println("\nProduits commandés :");

        for (Produit produit : produitsCommandes) {
            System.out.println(
                produit.getNom() + " : " +
                produit.getPrix() + " euros"
            );
        }

        System.out.println("\nMontant total : " + total + " euros");
    }
}