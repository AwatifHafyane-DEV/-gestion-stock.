package com.boutique.stock;

import java.util.Scanner;

public class GestionStock {

    static final int MAX_PRODUITS = 100;
    static int[] codesProduits = new int[MAX_PRODUITS];
    static String[] nomsProduits = new String[MAX_PRODUITS];
    static int[] quantites = new int[MAX_PRODUITS];
    static double[] prix = new double[MAX_PRODUITS];
    static int nbProduits = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choix;

        do {
            printMenu();
            System.out.print("Choisissez une option : ");
            choix = scanner.nextInt();
            scanner.nextLine(); // Consommer la fin de ligne

            switch (choix) {
                case 1:
                    if (nbProduits < MAX_PRODUITS) {
                        System.out.print("Code du produit : ");
                        int code = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Nom du produit : ");
                        String nom = scanner.nextLine();
                        System.out.print("Quantité : ");
                        int quantite = scanner.nextInt();
                        System.out.print("Prix : ");
                        double prixUnitaire = scanner.nextDouble();
                        ajouterProduit(code, nom, quantite, prixUnitaire);
                    } else {
                        System.out.println("Stock plein !");
                    }
                    break;
                case 2:
                    System.out.print("Code du produit à modifier : ");
                    int codeModif = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Nouveau nom : ");
                    String nouveauNom = scanner.nextLine();
                    System.out.print("Nouvelle quantité : ");
                    int nouvelleQuantite = scanner.nextInt();
                    System.out.print("Nouveau prix : ");
                    double nouveauPrix = scanner.nextDouble();
                    modifierProduit(codeModif, nouveauNom, nouvelleQuantite, nouveauPrix);
                    break;
                case 3:
                    System.out.print("Code du produit à supprimer : ");
                    int codeSupp = scanner.nextInt();
                    supprimerProduit(codeSupp);
                    break;
                case 4:
                    afficherProduits();
                    break;
                case 5:
                    System.out.print("Nom du produit à rechercher : ");
                    String nomRecherche = scanner.nextLine();
                    rechercherProduit(nomRecherche);
                    break;
                case 6:
                    calculerValeurStock();
                    break;
                case 0:
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Option invalide !");
            }
            System.out.println();
        } while (choix != 0);

        scanner.close();
    }

    public static void printMenu() {
        System.out.println("----- Gestion de Stock -----");
        System.out.println("1. Ajouter un produit");
        System.out.println("2. Modifier un produit");
        System.out.println("3. Supprimer un produit");
        System.out.println("4. Afficher la liste des produits");
        System.out.println("5. Rechercher un produit");
        System.out.println("6. Calculer la valeur totale du stock");
        System.out.println("0. Quitter");
    }

    public static void ajouterProduit(int code, String nom, int quantite, double prixUnitaire) {
        codesProduits[nbProduits] = code;
        nomsProduits[nbProduits] = nom;
        quantites[nbProduits] = quantite;
        prix[nbProduits] = prixUnitaire;
        nbProduits++;
        System.out.println("Produit ajouté avec succès.");
    }

    public static void modifierProduit(int code, String nouveauNom, int nouvelleQuantite, double nouveauPrix) {
        for (int i = 0; i < nbProduits; i++) {
            if (codesProduits[i] == code) {
                nomsProduits[i] = nouveauNom;
                quantites[i] = nouvelleQuantite;
                prix[i] = nouveauPrix;
                System.out.println("Produit modifié avec succès.");
                return;
            }
        }
        System.out.println("Produit introuvable.");
    }

    public static void supprimerProduit(int code) {
        for (int i = 0; i < nbProduits; i++) {
            if (codesProduits[i] == code) {
                for (int j = i; j < nbProduits - 1; j++) {
                    codesProduits[j] = codesProduits[j + 1];
                    nomsProduits[j] = nomsProduits[j + 1];
                    quantites[j] = quantites[j + 1];
                    prix[j] = prix[j + 1];
                }
                nbProduits--;
                System.out.println("Produit supprimé avec succès.");
                return;
            }
        }
        System.out.println("Produit introuvable.");
    }

    public static void afficherProduits() {
        if (nbProduits == 0) {
            System.out.println("Aucun produit en stock.");
        } else {
            System.out.println("Liste des produits :");
            for (int i = 0; i < nbProduits; i++) {
                System.out.printf("Code: %d | Nom: %s | Quantité: %d | Prix: %.2f\n",
                        codesProduits[i], nomsProduits[i], quantites[i], prix[i]);
            }
        }
    }

    public static void rechercherProduit(String nom) {
        boolean trouve = false;
        for (int i = 0; i < nbProduits; i++) {
            if (nomsProduits[i].equalsIgnoreCase(nom)) {
                System.out.printf("Produit trouvé : Code: %d | Nom: %s | Quantité: %d | Prix: %.2f\n",
                        codesProduits[i], nomsProduits[i], quantites[i], prix[i]);
                trouve = true;
                break;
            }
        }
        if (!trouve) {
            System.out.println("Produit introuvable.");
        }
    }

    public static void calculerValeurStock() {
        double valeurTotale = 0;
        for (int i = 0; i < nbProduits; i++) {
            valeurTotale += quantites[i] * prix[i];
        }
        System.out.printf("Valeur totale du stock : %.2f\n", valeurTotale);
    }
}