package model;

import java.util.Vector;

public class Recette {
    String titre;
    Categorie categorie;
    double duree;
    int difficulte;
    Vector<Ingredient> list_ingredient;
    Vector<String> etapes;

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public Categorie getCategorie() {
        return categorie;
    }

    public void setCategorie(Categorie categorie) {
        this.categorie = categorie;
    }

    public int getDifficulte() {
        return difficulte;
    }

    public void setDifficulte(int difficulte) {
        this.difficulte = difficulte;
    }

    public double getDuree() {
        return duree;
    }

    public void setDuree(double duree) {
        this.duree = duree;
    }

    public Vector<Ingredient> getList_ingredient() {
        return list_ingredient;
    }

    public void setList_ingredient(Vector<Ingredient> list_ingredient) {
        this.list_ingredient = list_ingredient;
    }

    public Vector<String> getEtapes() {
        return etapes;
    }

    public void setEtapes(Vector<String> etapes) {
        this.etapes = etapes;
    }

    public Recette(String titre, Categorie categorie, double duree, int difficulte, Vector<Ingredient> list_ingredient, Vector<String> etapes) {
        this.setTitre(titre);
        this.setCategorie(categorie);
        this.setDuree(duree);
        this.setDifficulte(difficulte);
        this.setList_ingredient(list_ingredient);
        this.setEtapes(etapes);
    }
}