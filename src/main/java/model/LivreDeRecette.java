package model;

import java.util.Vector;
import util.StringSimilarity;

public class LivreDeRecette {
    Vector<Recette> list_recette;

    public LivreDeRecette() {
        this.list_recette = new Vector<Recette>();
    }

    public Vector<Recette> getList_recette() {
        return list_recette;
    }

    public void setList_recette(Vector<Recette> list_recette) {
        this.list_recette = list_recette;
    }

    public void ajouterRecette(Recette new_recette){
        this.list_recette.add(new_recette);
    }

    public void supprimerRecette(String titreASupprimer){
        for (int i = 0; i < list_recette.size(); i++) {
            if (list_recette.get(i).getTitre().equals(titreASupprimer)) {
                list_recette.remove(i);
                System.out.println("✓ Recette '" + titreASupprimer + "' supprimée avec succès.");
                return;
            }
        }
        System.out.println("❌ Recette '" + titreASupprimer + "' non trouvée.");
    }

    public void supprimerRecette(int index){
        if (index >= 0 && index < list_recette.size()) {
            String titre = list_recette.get(index).getTitre();
            list_recette.remove(index);
            System.out.println("✓ Recette '" + titre + "' supprimée avec succès.");
        } else {
            System.out.println("❌ Index invalide.");
        }
    }

    public Recette chercherRecette(String titre){
        for(Recette r : this.list_recette){
            if(r.getTitre().equals(titre)){
                return r;
            }
        }
        return null;
    }

    public Vector<Recette> filtrerRecetteParCategorie(Categorie categorie){
        Vector<Recette> resultat = new Vector<Recette>();
        for(Recette r : this.list_recette){
            if(r.getCategorie().equals(categorie)){
                resultat.add(r);
            }
        }
        return resultat;
    }

    public void afficherRecette(Recette recette){
        System.out.println("Titre : " + recette.getTitre());
        System.out.println("Catégorie : " + recette.getCategorie().getNom_categorie());
        System.out.println("Durée : " + recette.getDuree() + " minutes");
        System.out.println("Difficulté : " + recette.getDifficulte() + "/5");
        System.out.println("Ingrédients : ");
        for(Ingredient i : recette.getList_ingredient()){
            System.out.println("- " + i.getQuantite() + " " + i.getUnite() + " de " + i.getNom());
        }
        System.out.println("Étapes : ");
        int step = 1;
        for(String e : recette.getEtapes()){
            System.out.println(step + ". " + e);
            step++;
        }
    }

    /**
     * Recherche intelligente avec similarité
     */
    public Vector<Recette> chercherRecettesIntelligente(String motCle) {
        Vector<Recette> resultats = new Vector<>();
        String motCleLower = motCle.toLowerCase();
        
        for (Recette recette : list_recette) {
            String titreLower = recette.getTitre().toLowerCase();
            
            // Recherche exacte d'abord
            if (titreLower.contains(motCleLower)) {
                resultats.add(recette);
            }
            // Puis recherche similaire pour chaque mot du titre
            else {
                String[] motsTitre = titreLower.split(" ");
                for (String motTitre : motsTitre) {
                    if (StringSimilarity.areSimilar(motTitre, motCleLower, 75.0)) {
                        resultats.add(recette);
                        break;
                    }
                }
            }
        }
        return resultats;
    }
    
    /**
     * Recherche une recette avec correspondance exacte ou similaire
     */
    public Recette chercherRecetteSimilaire(String titre) {
        // D'abord essayer une correspondance exacte
        Recette exacte = chercherRecette(titre);
        if (exacte != null) return exacte;
        
        // Puis chercher une correspondance similaire
        for (Recette recette : list_recette) {
            if (StringSimilarity.areSimilar(recette.getTitre(), titre, 75.0)) {
                return recette;
            }
        }
        return null;
    }
    
    /**
     * Trouve toutes les recettes similaires à un titre donné
     */
    public Vector<Recette> chercherRecettesSimilaires(String titre, double seuil) {
        Vector<Recette> similaires = new Vector<>();
        
        for (Recette recette : list_recette) {
            double similarite = StringSimilarity.calculateSimilarity(recette.getTitre(), titre);
            if (similarite >= seuil) {
                similaires.add(recette);
            }
        }
        
        // Trier par similarité décroissante
        similaires.sort((r1, r2) -> {
            double sim1 = StringSimilarity.calculateSimilarity(r1.getTitre(), titre);
            double sim2 = StringSimilarity.calculateSimilarity(r2.getTitre(), titre);
            return Double.compare(sim2, sim1);
        });
        
        return similaires;
    }
    
    /**
     * Recherche par ingrédient avec similarité
     */
    public Vector<Recette> chercherParIngredientSimilaire(String ingredient) {
        Vector<Recette> resultats = new Vector<>();
        
        for (Recette recette : list_recette) {
            for (Ingredient ing : recette.getList_ingredient()) {
                if (StringSimilarity.areSimilar(ing.getNom(), ingredient, 80.0)) {
                    if (!resultats.contains(recette)) {
                        resultats.add(recette);
                    }
                }
            }
        }
        return resultats;
    }

    /**
     * Recherche des recettes contenant un mot-clé dans le titre
     */
    public Vector<Recette> chercherRecettesParMotCle(String motCle) {
        Vector<Recette> resultats = new Vector<>();
        
        for (Recette recette : list_recette) {
            if (recette.getTitre().toLowerCase().contains(motCle.toLowerCase())) {
                resultats.add(recette);
            }
        }
        return resultats;
    }

    /**
     * Recherche avancée dans titre ET ingrédients
     */
    public Vector<Recette> rechercheAvancee(String motCle) {
        Vector<Recette> resultats = new Vector<>();
        String motCleLower = motCle.toLowerCase();
        
        for (Recette recette : list_recette) {
            boolean trouve = false;
            
            // Recherche dans le titre
            if (recette.getTitre().toLowerCase().contains(motCleLower)) {
                trouve = true;
            }
            
            // Recherche dans les ingrédients
            if (!trouve) {
                for (Ingredient ingredient : recette.getList_ingredient()) {
                    if (ingredient.getNom().toLowerCase().contains(motCleLower)) {
                        trouve = true;
                        break;
                    }
                }
            }
            
            if (trouve && !resultats.contains(recette)) {
                resultats.add(recette);
            }
        }
        return resultats;
    }
}