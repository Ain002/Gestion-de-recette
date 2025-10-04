package model;

Public class LivreDeRecette {
    Vector<Recette> list_recette;

    public Vector<Recette> getList_recette() {
        return list_recette;
    }

    public void setList_recette(Vector<Recette> list_recette) {
        this.list_recette = list_recette;
    }

    Public void ajouterRecette(Recette new_recette){
        this.list_recette.add(new_recette);
    }

    Public void supprimerRecette(int index_recette){
        this.list_recette.remove()
    }
}