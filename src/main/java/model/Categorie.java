package model;

public class Categorie {
    String nom_categorie;

    public Categorie(String nom_categorie) {
        this.nom_categorie = nom_categorie;
    }

    public String getNom_categorie() {
        return nom_categorie;
    }

    public void setNom_categorie(String nom_categorie) {
        this.nom_categorie = nom_categorie;
    }
}