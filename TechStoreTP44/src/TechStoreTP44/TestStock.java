package TechStoreTP44;


import java.util.ArrayList;
import java.util.Scanner;

public class TestStock {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<String> noms = new ArrayList<String>();
        ArrayList<Double> prix = new ArrayList<Double>();
        ArrayList<Long> quantites = new ArrayList<Long>();

        noms.add("Micro Casque 588 Filaire");
        prix.add(59.0);
        quantites.add(10L);

        noms.add("Clavier Gamer RGB");
        prix.add(120.0);
        quantites.add(5L);

        Stock stock = new Stock(noms, prix, quantites);

        int choix = -1;
        while (choix != 5) {
            System.out.println("========== GESTION DU STOCK TECHSTORE ==========");
            System.out.println("0 - Ajouter un article");
            System.out.println("1 - Augmenter la quantité d'un article");
            System.out.println("2 - Modifier un article");
            System.out.println("3 - Supprimer un article");
            System.out.println("4 - Consulter le stock");
            System.out.println("5 - Quitter");
            System.out.print("Votre choix : ");

            try {
                choix = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException ex) {
                System.out.println("Choix invalide.");
                continue;
            }

            try {
                if (choix == 0) {
                    System.out.print("Nom : ");
                    String nom = sc.nextLine();
                    System.out.print("Prix : ");
                    double p = Double.parseDouble(sc.nextLine());
                    System.out.print("Quantité : ");
                    long q = Long.parseLong(sc.nextLine());
                    if (q < 0 || p < 0) {
                        System.out.println("Prix ou quantité invalide.");
                    } else {
                        stock.ajouterArticle(nom, p, q);
                        System.out.println("Article ajouté avec succès.");
                    }
                } else if (choix == 1) {
                    System.out.print("Référence : ");
                    String ref = sc.nextLine();
                    System.out.print("Quantité à ajouter : ");
                    long q = Long.parseLong(sc.nextLine());
                    if (stock.trouverArticle(ref) == null) {
                        System.out.println("Article introuvable.");
                    } else if (stock.incrementerQuantiteArticle(ref, q)) {
                        System.out.println("Quantité augmentée avec succès.");
                    } else {
                        System.out.println("Quantité invalide.");
                    }
                } else if (choix == 2) {
                    System.out.print("Référence : ");
                    String ref = sc.nextLine();
                    if (stock.trouverArticle(ref) == null) {
                        System.out.println("Article introuvable.");
                    } else {
                        System.out.print("Nouveau nom : ");
                        String nom = sc.nextLine();
                        System.out.print("Nouveau prix : ");
                        double p = Double.parseDouble(sc.nextLine());
                        System.out.print("Nouvelle quantité : ");
                        long q = Long.parseLong(sc.nextLine());
                        if (q < 0 || p < 0) {
                            System.out.println("Prix ou quantité invalide.");
                        } else {
                            stock.modifierArticle(ref, nom, p, q);
                            System.out.println("Article modifié avec succès.");
                        }
                    }
                } else if (choix == 3) {
                    System.out.print("Référence : ");
                    String ref = sc.nextLine();
                    if (stock.supprimerArticle(ref)) {
                        System.out.println("Article supprimé avec succès.");
                    } else {
                        System.out.println("Article introuvable.");
                    }
                } else if (choix == 4) {
                    if (stock.getArticleNb() == 0) {
                        System.out.println("Le stock est vide.");
                    } else {
                        System.out.print(stock);
                    }
                } else if (choix == 5) {
                    System.out.println("Au revoir !");
                } else {
                    System.out.println("Choix invalide.");
                }
            } catch (NumberFormatException ex) {
                System.out.println("Valeur numérique invalide.");
            }
        }
        sc.close();
    }
}