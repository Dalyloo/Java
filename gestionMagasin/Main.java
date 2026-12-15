/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionMagasin;

/**
 *
 * @author daly3
 */

import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Magasin magasin = new Magasin();
        magasin.ajouterProduit(new Produit(1, "Clavier", 45.0, 5));
        magasin.ajouterProduit(new Produit(2, "Souris", 25.0, 10));
        magasin.ajouterProduit(new Produit(3, "Ecran", 180.0, 3));
        magasin.ajouterProduit(new Produit(4, "Casque", 60.0, 4));

        Client client = new Client(1, "Lina", "lina@mail.com");
        Panier panier = new Panier();
        int idCommande = 1;

        int choix = 0;
        while (choix != 5) {
            System.out.println("\n--- Menu Magasin ---");
            System.out.println("1. Afficher les produits disponibles");
            System.out.println("2. Ajouter un produit au panier");
            System.out.println("3. Afficher le panier");
            System.out.println("4. Passer la commande");
            System.out.println("5. Quitter");
            System.out.print("Votre choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            if (choix == 1) {
                magasin.afficherProduitsDisponibles();
            } else if (choix == 2) {
                System.out.print("Nom du produit : ");
                String nom = sc.nextLine();
                Produit p = magasin.trouverProduitParNom(nom);
                if (p != null && p.getQuantite() > 0) {
                    panier.ajouterProduit(p);
                    p.setQuantite(p.getQuantite() - 1);
                    System.out.println(p.getNom() + " ajouté au panier.");
                } else {
                    System.out.println("Produit introuvable ou plus en stock.");
                }
            } else if (choix == 3) {
                if (panier.getProduits().isEmpty()) {
                    System.out.println("Le panier est vide.");
                } else {
                    panier.afficherPanier();
                    System.out.println("Total : " + panier.calculerTotal());
                }
            } else if (choix == 4) {
                if (panier.getProduits().isEmpty()) {
                    System.out.println("Impossible, le panier est vide.");
                } else {
                    Commande cmd = new Commande(idCommande, client, panier);
                    cmd.afficherDetailsCommande();
                    idCommande++;
                    panier.getProduits().clear();
                }
            } else if (choix == 5) {
                System.out.println("Au revoir !");
            } else {
                System.out.println("Choix invalide.");
            }
        }

        sc.close();
    }
}
