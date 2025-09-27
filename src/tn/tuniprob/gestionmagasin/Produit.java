package tn.tuniprob.gestionmagasin;

import java.time.LocalDate;

public class Produit {
    private int identifiant;
    private String libelle;
    private String marque;
    private float prix;
    private LocalDate date;

    public Produit(int identifiant, String libelle, String marque, float prix, LocalDate date) {
        this.identifiant = identifiant;
        this.libelle = libelle;
        this.marque = marque;
        this.prix = prix;
        this.date = date;
    }

    public Produit() {}

    public int getIdentifiant() {
        return identifiant;
    }

    public void setIdentifiant(int identifiant) {
        this.identifiant = identifiant;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public float getPrix() {
        return prix;
    }

    public void setPrix(float prix) {
        this.prix = prix;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String toString() {
        return "Produit{" +
                "id=" + identifiant +
                ", libelle='" + libelle + '\'' +
                ", marque='" + marque + '\'' +
                ", prix=" + prix +
                ", date=" + date +
                '}';
    }

    public void afficher() {
        System.out.println(this.toString());
    }
}

