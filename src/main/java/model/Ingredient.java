package model;

Public class Ingredient(){
    string nom;
    double quantite;
    string unite;

    public string getUnite() {
        return unite;
    }

    public void setUnite(string unite) {
        this.unite = unite;
    }

    public double getQuantite() {
        return quantite;
    }

    public void setQuantite(double quantite) {
        this.quantite = quantite;
    }

    public string getNom() {
        return nom;
    }

    public void setNom(string nom) {
        this.nom = nom;
    }
}