import model.*;
import util.StringSimilarity;

import java.util.Scanner;
import java.util.Vector;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== TEST DU SYSTÈME DE GESTION DE RECETTES ===\n");
        
        // Test 1: Création des catégories
        System.out.println("1. Test de création des catégories:");
        Categorie entrée = new Categorie("Entrée");
        Categorie platPrincipal = new Categorie("Plat principal");
        Categorie dessert = new Categorie("Dessert");
        
        System.out.println("✓ Catégories créées: " + entrée.getNom_categorie() + 
                          ", " + platPrincipal.getNom_categorie() + 
                          ", " + dessert.getNom_categorie());
        System.out.println();
        
        // Test 2: Création des ingrédients
        System.out.println("2. Test de création des ingrédients:");
        Vector<Ingredient> ingredientsPates = new Vector<>();
        ingredientsPates.add(new Ingredient("Pâtes", 500, "g"));
        ingredientsPates.add(new Ingredient("Tomates", 400, "g"));
        ingredientsPates.add(new Ingredient("Ail", 2, "gousses"));
        ingredientsPates.add(new Ingredient("Huile d'olive", 3, "cuillères à soupe"));
        
        Vector<Ingredient> ingredientsTarte = new Vector<>();
        ingredientsTarte.add(new Ingredient("Pâte brisée", 1, "rouleau"));
        ingredientsTarte.add(new Ingredient("Pommes", 4, "unités"));
        ingredientsTarte.add(new Ingredient("Sucre", 100, "g"));
        ingredientsTarte.add(new Ingredient("Cannelle", 1, "cuillère à café"));
        
        System.out.println("✓ Ingrédients créés pour les recettes");
        System.out.println();
        
        // Test 3: Création des étapes
        System.out.println("3. Test de création des étapes:");
        Vector<String> etapesPates = new Vector<>();
        etapesPates.add("Faire bouillir de l'eau salée dans une grande casserole");
        etapesPates.add("Cuire les pâtes selon les indications du paquet");
        etapesPates.add("Faire chauffer l'huile d'olive dans une poêle");
        etapesPates.add("Faire revenir l'ail haché");
        etapesPates.add("Ajouter les tomates concassées et cuire 10 minutes");
        etapesPates.add("Égoutter les pâtes et mélanger avec la sauce");
        
        Vector<String> etapesTarte = new Vector<>();
        etapesTarte.add("Préchauffer le four à 180°C");
        etapesTarte.add("Étaler la pâte dans un moule à tarte");
        etapesTarte.add("Éplucher et couper les pommes en lamelles");
        etapesTarte.add("Disposer les pommes sur la pâte");
        etapesTarte.add("Saupoudrer de sucre et de cannelle");
        etapesTarte.add("Cuire 35 minutes au four");
        
        System.out.println("✓ Étapes créées pour les recettes");
        System.out.println();
        
        // Test 4: Création des recettes
        System.out.println("4. Test de création des recettes:");
        Recette patesAuTomate = new Recette(
            "Pâtes à la tomate", 
            platPrincipal, 
            25.0, 
            2, 
            ingredientsPates, 
            etapesPates
        );
        
        Recette tarteAuxPommes = new Recette(
            "Tarte aux pommes", 
            dessert, 
            60.0, 
            3, 
            ingredientsTarte, 
            etapesTarte
        );
        
        System.out.println("✓ Recette créée: " + patesAuTomate.getTitre() + 
                          " (Difficulté: " + patesAuTomate.getDifficulte() + "/5)");
        System.out.println("✓ Recette créée: " + tarteAuxPommes.getTitre() + 
                          " (Difficulté: " + tarteAuxPommes.getDifficulte() + "/5)");
        System.out.println();
        
        // Test 5: Création du livre de recettes
        System.out.println("5. Test de création du livre de recettes:");
        LivreDeRecette livre = new LivreDeRecette();
        livre.ajouterRecette(patesAuTomate);
        livre.ajouterRecette(tarteAuxPommes);
        
        System.out.println("✓ Livre de recettes créé avec " + 
                          livre.getList_recette().size() + " recettes");
        System.out.println();
        
        // // Test 6: Affichage d'une recette complète
        // System.out.println("6. Test d'affichage d'une recette complète:");
        // System.out.println("=====================================");
        // livre.afficherRecette(patesAuTomate);
        // System.out.println("=====================================");
        // System.out.println();
        
        // // Test 7: Recherche de recette
        // System.out.println("7. Test de recherche de recette:");
        // Recette recetteTrouvee = livre.chercherRecette("Tarte aux pommes");
        // if (recetteTrouvee != null) {
        //     System.out.println("✓ Recette trouvée: " + recetteTrouvee.getTitre());
        // } else {
        //     System.out.println("✗ Recette non trouvée");
        // }
        
        // Recette recetteInexistante = livre.chercherRecette("Pizza");
        // if (recetteInexistante == null) {
        //     System.out.println("✓ Recherche d'une recette inexistante: OK (null retourné)");
        // }
        // System.out.println();
        
        // // Test 8: Filtrage par catégorie
        // System.out.println("8. Test de filtrage par catégorie:");
        // Vector<Recette> desserts = livre.filtrerRecetteParCategorie(dessert);
        // System.out.println("✓ Recettes de dessert trouvées: " + desserts.size());
        // for (Recette r : desserts) {
        //     System.out.println("  - " + r.getTitre());
        // }
        
        // Vector<Recette> plats = livre.filtrerRecetteParCategorie(platPrincipal);
        // System.out.println("✓ Recettes de plat principal trouvées: " + plats.size());
        // for (Recette r : plats) {
        //     System.out.println("  - " + r.getTitre());
        // }
        // System.out.println();
        
        // // Test 9: Suppression d'une recette
        // System.out.println("9. Test de suppression d'une recette:");
        // int tailleAvant = livre.getList_recette().size();
        // livre.supprimerRecette(0); // Supprime la première recette
        // int tailleApres = livre.getList_recette().size();
        
        // if (tailleApres == tailleAvant - 1) {
        //     System.out.println("✓ Recette supprimée avec succès");
        //     System.out.println("  Nombre de recettes avant: " + tailleAvant);
        //     System.out.println("  Nombre de recettes après: " + tailleApres);
        // } else {
        //     System.out.println("✗ Erreur lors de la suppression");
        // }
        // System.out.println();
        
        // // Test 10: Test des getters et setters
        // System.out.println("10. Test des getters et setters:");
        // Recette nouvelleRecette = new Recette("Test", entrée, 15.0, 1, new Vector<>(), new Vector<>());
        // nouvelleRecette.setTitre("Salade César");
        // nouvelleRecette.setDuree(20.0);
        // nouvelleRecette.setDifficulte(2);
        
        // System.out.println("✓ Titre modifié: " + nouvelleRecette.getTitre());
        // System.out.println("✓ Durée modifiée: " + nouvelleRecette.getDuree() + " minutes");
        // System.out.println("✓ Difficulté modifiée: " + nouvelleRecette.getDifficulte() + "/5");
        // System.out.println();
        
        // System.out.println("=== TOUS LES TESTS SONT TERMINÉS ===");
        // System.out.println("✓ Système de gestion de recettes fonctionnel!");

        // 11. Création de la console interactive

        Scanner scanner = new Scanner(System.in);
        String commande = "";
        while (!commande.equals("exit")) {
            afficherMenu();
            System.out.print("➤ Votre choix: ");
            commande = scanner.nextLine().toLowerCase().trim();
            
            switch (commande) {
                case "add":
                    Scanner scannerAdd = new Scanner(System.in);
                    System.out.print("Titre de la recette: ");
                    String titre = scannerAdd.nextLine();
                    System.out.print("Catégorie (Entrée, Plat principal, Dessert): ");
                    String catInput = scannerAdd.nextLine();
                    Categorie cat;
                    if (catInput.equalsIgnoreCase("Entrée")) {
                        cat = entrée;
                    } else if (catInput.equalsIgnoreCase("Plat principal")) {
                        cat = platPrincipal;
                    } else if (catInput.equalsIgnoreCase("Dessert")) {
                        cat = dessert;
                    } else {
                        System.out.println("Catégorie inconnue. Recette non ajoutée.");
                        break;
                    // Ajouter une nouvelle recette
                    }
                case "remove":
                    Scanner scannerRemove = new Scanner(System.in);
                    System.out.print("Titre de la recette à supprimer: ");
                    String titreASupprimer = scannerRemove.nextLine();
                    livre.supprimerRecette(titreASupprimer);
                    break;
                case "list":
                    for (Recette r : livre.getList_recette()) {
                        System.out.println("- " + r.getTitre() + " (" + r.getCategorie().getNom_categorie() + ")");
                    }
                    // Lister les recettes
                    break;
                case "search":
                    Scanner scannerSearch = new Scanner(System.in);
                    System.out.print("Titre de la recette à chercher: ");
                    String titreRecherche = scannerSearch.nextLine();
                    
                    // Recherche exacte d'abord
                    Recette trouvee = livre.chercherRecette(titreRecherche);
                    if (trouvee != null) {
                        System.out.println("✓ Recette trouvée (correspondance exacte):");
                        livre.afficherRecette(trouvee);
                    } else {
                        // Recherche similaire
                        Vector<Recette> similaires = livre.chercherRecettesSimilaires(titreRecherche, 60.0);
                        if (!similaires.isEmpty()) {
                            System.out.println("Recettes similaires trouvées:");
                            for (int i = 0; i < Math.min(3, similaires.size()); i++) {
                                Recette r = similaires.get(i);
                                double similarite = StringSimilarity.calculateSimilarity(r.getTitre(), titreRecherche);
                                System.out.println((i+1) + ". " + r.getTitre() + 
                                                 " (similarité: " + String.format("%.1f", similarite) + "%)");
                            }
                        } else {
                            System.out.println("Aucune recette trouvée.");
                        }
                    }
                    break;
                case "exit":
                    System.out.println("Au revoir!");
                    break;
                case "find":
                    Scanner scannerFind = new Scanner(System.in);
                    System.out.print("Entrez un mot-clé à rechercher (ex: tarte, tomate, etc.): ");
                    String motCle = scannerFind.nextLine();
                    
                    Vector<Recette> recettesTrouvees = livre.chercherRecettesParMotCle(motCle);
                    
                    if (recettesTrouvees.isEmpty()) {
                        System.out.println("❌ Aucune recette trouvée contenant '" + motCle + "'");
                        
                        // Proposer une recherche similaire
                        System.out.println("🔍 Recherche de recettes similaires...");
                        Vector<Recette> similaires = livre.chercherRecettesIntelligente(motCle);
                        
                        if (!similaires.isEmpty()) {
                            System.out.println("✨ Recettes similaires trouvées:");
                            for (Recette r : similaires) {
                                System.out.println("  • " + r.getTitre() + " (" + r.getCategorie().getNom_categorie() + ")");
                            }
                        }
                    } else {
                        System.out.println("✅ " + recettesTrouvees.size() + " recette(s) trouvée(s) contenant '" + motCle + "':");
                        for (Recette r : recettesTrouvees) {
                            System.out.println("  🍽️  " + r.getTitre() + " (" + r.getCategorie().getNom_categorie() + 
                                             ", " + r.getDuree() + " min, difficulté " + r.getDifficulte() + "/5)");
                        }
                        
                        // Proposer d'afficher une recette
                        if (recettesTrouvees.size() == 1) {
                            System.out.print("Voulez-vous afficher cette recette ? (o/n): ");
                            String reponse = scannerFind.nextLine();
                            if (reponse.equalsIgnoreCase("o") || reponse.equalsIgnoreCase("oui")) {
                                livre.afficherRecette(recettesTrouvees.get(0));
                            }
                        } else if (recettesTrouvees.size() <= 5) {
                            System.out.print("Voulez-vous afficher une de ces recettes ? Entrez le numéro (0 pour ignorer): ");
                            try {
                                int choix = Integer.parseInt(scannerFind.nextLine());
                                if (choix > 0 && choix <= recettesTrouvees.size()) {
                                    livre.afficherRecette(recettesTrouvees.get(choix - 1));
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Numéro invalide.");
                            }
                        }
                    }
                    break;
                default:
                    System.out.println("Commande inconnue");
            }
        }
    }
    
    public static void afficherMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("📚 GESTION DE RECETTES - MENU PRINCIPAL");
        System.out.println("=".repeat(50));
        System.out.println("add    - ➕ Ajouter une nouvelle recette");
        System.out.println("remove - ❌ Supprimer une recette");
        System.out.println("list   - 📋 Afficher toutes les recettes");
        System.out.println("search - 🔍 Rechercher une recette précise");
        System.out.println("find   - 🎯 Trouver des recettes par mot-clé");
        System.out.println("filter - 🏷️  Filtrer par catégorie");
        System.out.println("exit   - 🚪 Quitter l'application");
        System.out.println("=".repeat(50));
    }
}