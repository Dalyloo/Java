/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionMagasin;

/**
 *
 * @author daly3
 */

import java.util.ArrayList;
import java.util.List; 

public class Commande {
    private int idCommande;
    private Client client; 
    private List<Produit> produitCommandes; 
    private double total; 
    
    public Commande(int idCommande, Client client, Panier panier){
        this.idCommande=idCommande; 
        this.client=client; 
        this.produitCommandes= new ArrayList<>(panier.getProduits());
        this.total=panier.calculerTotal();
    }
    
    public void afficherDetailsCommande(){
        System.out.println("\n=== Détails de la commande n°" + idCommande + " ===");
        client.afficherDetails();
        System.out.println("Produits commandés :");
        for (Produit p : this.produitCommandes) {
            System.out.println(" " + p.getNom() + " : " + p.getPrix());
        }
        System.out.println("Montant total : " + total);
    }
    
    
}
