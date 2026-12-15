/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionMagasin;
import java.util.Scanner;
import java.util.ArrayList;
/**
 *
 * @author Fred
 */
public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Client client1 = new Client(1,"Jean Soma","jean@gmail.com");

        Magasin magasin = new Magasin();

        Produit p1 = new Produit(1, "Ordinateur", 799.99, 5);
        Produit p2 = new Produit(2, "Telephone", 499.99, 10);
        Produit p3 = new Produit(3, "Souris", 29.99, 20);
        Produit p4 = new Produit(4, "Clavier", 59.99, 15);
        Produit p5 = new Produit(5, "Casque", 89.99, 8);

        magasin.ajouterProduit(p1);
        magasin.ajouterProduit(p2);
        magasin.ajouterProduit(p3);
        magasin.ajouterProduit(p4);
        magasin.ajouterProduit(p5);

        Panier panier = new Panier();

        int choix;

        do {

            System.out.println("\n--- Menu Magasin ---");
            System.out.println("1. Afficher les produits disponibles");
            System.out.println("2. Ajouter un produit au panier");
            System.out.println("3. Afficher le panier");
            System.out.println("4. Passer la commande");
            System.out.println("5. Quitter");
            System.out.print("Votre choix : ");

            choix = scanner.nextInt();
            scanner.nextLine();

            switch (choix) {

                case 1:

                    magasin.afficherProduitsDisponibles();

                    break;

                case 2:

                    System.out.print("Nom du produit : ");
                    String nom = scanner.nextLine();

                    Produit produit = magasin.trouverProduitParNom(nom);

                    if (produit != null && produit.getQuantite() > 0) {

                        panier.ajouterProduit(produit);

                    } else {

                        System.out.println(
                            "Produit introuvable ou indisponible."
                        );
                    }

                    break;

                case 3:

                    panier.afficherPanier();

                    break;

                case 4:

                    ArrayList<Produit> produits = panier.getProduits();

                    if (produits.isEmpty()) {

                        System.out.println("Votre panier est vide.");

                    } else {

                        boolean stockDisponible = true;

                        for (Produit p : produits) {

                            int nombreDemande = 0;

                            for (Produit autre : produits) {
                                if (autre == p) {
                                    nombreDemande++;
                                }
                            }

                            if (nombreDemande > p.getQuantite()) {
                                stockDisponible = false;
                            }
                        }

                        if (stockDisponible) {

                            Commande commande = new Commande(client1, produits);

                            for (Produit p : produits) {
                                p.setQuantite(p.getQuantite() - 1);
                            }

                            commande.afficherDetailsCommande();

                            panier.viderPanier();

                            System.out.println("Commande validée !");

                        } else {

                            System.out.println("Stock insuffisant pour votre commande.");
                        }
                    }

                    break;

                case 5:

                    System.out.println("Merci pour votre visite !");

                    break;

                default:

                    System.out.println("Choix invalide.");
            }

        } while (choix != 5);

        scanner.close();
    }
}