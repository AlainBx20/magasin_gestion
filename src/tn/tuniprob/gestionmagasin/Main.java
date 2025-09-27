package tn.tuniprob.gestionmagasin;

public class Main {
    public static void main(String[] args) {
        // Création des produits
        Produit pr1 = new Produit(1021, "lait", "delice", 0, java.time.LocalDate.now());
        Produit pr2 = new Produit(2510, "yaourt", "vitalait", 0, java.time.LocalDate.now());
        Produit pr3 = new Produit(3250, "Tomate", "Sicam", 1.200f, java.time.LocalDate.now());

        // Affichage initial
        pr1.afficher();
        pr2.afficher();
        pr3.afficher();

        // Modification du prix du produit 1
        pr1.setPrix(0.700f);
        System.out.println("Le nouveau prix du produit 1 est: " + pr1.getPrix());
        pr1.afficher();

        // Modification du prix du produit 2
        pr2.setPrix(0.500f);
        System.out.println("Le nouveau prix du produit 2 est: " + pr2.getPrix());
        pr2.afficher();

        // Create magasin instances and display their products
        magasin m1 = new magasin();
        m1.setTab(new Produit[]{pr1, pr2, pr3, pr1, pr2, pr3});
        magasin m2 = new magasin();
        m2.setTab(new Produit[]{pr1, pr2});
        m1.afficher(m1.getTab());
        m2.afficher(m2.getTab());

        // Count total products in all stores
        magasin[] magasins = {m1, m2};
        int totalProduits = magasin.getTotalProduits(magasins);
        System.out.println("Nombre totale des Produits est :  " + totalProduits);
    }
}