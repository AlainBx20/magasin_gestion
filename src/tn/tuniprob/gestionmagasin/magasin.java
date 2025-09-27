package tn.tuniprob.gestionmagasin;

import java.time.LocalDate;

public class magasin {

    private int identifiant;
    private String adresse;
    private Produit[] Produits;
    private static final int CAPACITE = 50;
    private Produit[] tab = new Produit[CAPACITE];

    public magasin() {
        tab = new Produit[CAPACITE];
        // Initialisation des Produits
        tab[0] = new Produit(1021, "lait", "delice", 0, LocalDate.now());
        tab[1] = new Produit(2510, "yaourt", "vitalait", 0, LocalDate.now());
        tab[2] = new Produit(3250, "Tomate", "Sicam", 1.200f, LocalDate.now());
        tab[3] = new Produit(4120, "Pain", "Boulangerie", 0.800f, LocalDate.now());
        tab[4] = new Produit(5230, "Fromage", "Lactalis", 2.500f, LocalDate.now());
    }


    public void afficher (Produit[] p){
        for (int i =0; i < CAPACITE; i++) {
            if (p[i] != null) {
                System.out.println(p[i].toString());
            }
        }
    }

    public Produit[] getTab() {
        return tab;
    }

    public void setTab(Produit[] Produits) {
        for (int i = 0; i < Produits.length && i < CAPACITE; i++) {
            tab[i] = Produits[i];
        }
    }

    public static int getTotalProduits(magasin[] magasins) {
        int total = 0;
        for (magasin m : magasins) {
            for (Produit p : m.getTab()) {
                if (p != null) total++;
            }
        }
        return total;
    }

    public void setIdentifiant(int identifiant) {
        this.identifiant= identifiant;
    }

    public int getIdentifiant() {
        return identifiant;
    }

    //others getters and setters

    public String getAdresse() {
        return adresse;
    }
    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }
    public Produit[] getProduits() {
        return Produits;
    }
    public void setProduits(Produit[] Produits) {
        this.Produits = Produits;
    }
    }
