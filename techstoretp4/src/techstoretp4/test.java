package techstoretp4;

import java.util.ArrayList;

public class test {
public static void main(String[] args) {
	System.out.println("La création des personnes commence :");
    adresse a1 = new adresse("Monastir", 5000);
    adresse a2 = new adresse("Ben Arous", 1133);
    adresse a3 = new adresse("Ben Arous", 1145);

    System.out.println("L'adresse a1: " + a1);
    System.out.println("L'adresse a2: " + a2);
    System.out.println("L'adresse a3: " + a3);

    personne p1 = new personne("01111111", "Kbayer", "Jasser", "Jendouba", 8160);
    personne p2 = new personne("02222222", "Smida", "Ghayth", a1);
    System.out.println("La personne p1: " + p1);
    System.out.println("La personne p2: " + p2);
    p1.setnom("Ben Ali");
    p1.setprenom("Mohamed");
    a2.setGouvernorat("Monastir");
    a2.setcodePostal(5000);
    System.out.println(" Après modifications");
    System.out.println("La personne p1 modifiée: " + p1);
    System.out.println("La personne p2 : " + p2);
    System.out.println();
}

private static void partie2() {
    Scanner sc = new Scanner(System.in);

    ArrayList<String> noms = new ArrayList<>();
    ArrayList<Double> prix = new ArrayList<>();
    ArrayList<Long> quantites = new ArrayList<>();

    noms.add("Apple iPad 8e Génération");
    prix.add(1269.0);
    quantites.add(8L);
    noms.add("Micro Casque 588 Filaire");
    prix.add(59.0);
    quantites.add(15L);
    noms.add("Souris Logitech M185");
    prix.add(35.0);
    quantites.add(20L);

    stock stock = new stock(noms, prix, quantites);

    int choix;
    do {
        System.out.println("========== GESTION DU STOCK TECHSTORE ==========");
        System.out.println("0 - Ajouter un article");
        System.out.println("1 - Augmenter la quantité d’un article");
        System.out.println("2 - Modifier un article");
        System.out.println("3 - Supprimer un article");
        System.out.println("4 - Consulter le stock");
        System.out.println("5 - Quitter");
        System.out.print("Votre choix : ");
        choix = lireEntier(sc);

        switch (choix) {
            case 0:
                System.out.print("Nom : ");
                String nom = sc.nextLine().trim();
                System.out.print("Prix (TND) : ");
                double p = lireDouble(sc);
                System.out.print("Quantité : ");
                long q = lireLong(sc);
                if (nom.isEmpty() || p < 0 || q < 0) {
                    System.out.println("Données invalides : article non ajouté.");
                } else {
                    stock.ajouterArticle(nom, p, q);
                    System.out.println("Article ajouté avec succès.");
                }
                break;
            case 1:
                System.out.print(stock);
                System.out.print("Référence de l’article : ");
                String ref1 = sc.nextLine().trim();
                if (stock.trouverArticle(ref1) == null) {
                    System.out.println("Article introuvable.");
                    break;
                }
                System.out.print("Quantité à ajouter : ");
                long q1 = lireLong(sc);
                if (stock.incrementerQuantiteArticle(ref1, q1)) {
                    System.out.println("Quantité augmentée avec succès.");
                } else {
                    System.out.println("Quantité invalide.");
                }
                break;
            case 2:
                System.out.print(stock);
                System.out.print("Référence de l’article à modifier : ");
                String ref2 = sc.nextLine().trim();
                element e = stock.trouverArticle(ref2);
                if (e == null) {
                    System.out.println("Article introuvable.");
                    break;
                }
                System.out.print("Nouveau nom : ");
                String nn = sc.nextLine().trim();
                System.out.print("Nouveau prix (TND) : ");
                double np = lireDouble(sc);
                System.out.print("Nouvelle quantité : ");
                long nq = lireLong(sc);
                if (nn.isEmpty() || !stock.modifierArticle(ref2, nn, np, nq)) {
                    System.out.println("Données invalides : article non modifié.");
                } else {
                    System.out.println("Article modifié avec succès.");
                }
                break;
            case 3:
                System.out.print(stock);
                System.out.print("Référence de l’article à supprimer : ");
                String ref3 = sc.nextLine().trim();
                if (stock.supprimerArticle(ref3)) {
                    System.out.println("Article supprimé avec succès.");
                } else {
                    System.out.println("Article introuvable.");
                }
                break;
            case 4:
                if (stock.getArticleNb() == 0) {
                    System.out.println("Le stock est vide.");
                } else {
                    System.out.print(stock);
                }
                break;
            case 5:
                System.out.println("Au revoir.");
                break;
            default:
                System.out.println("Choix invalide.");
        }
        System.out.println();
    } while (choix != 5);

    sc.close();
}

private static int lireEntier(Scanner sc) {
    try {
        return Integer.parseInt(sc.nextLine().trim());
    } catch (NumberFormatException ex) {
        return -1;
    }
}

private static long lireLong(Scanner sc) {
    try {
        return Long.parseLong(sc.nextLine().trim());
    } catch (NumberFormatException ex) {
        return -1;
    }
}

private static double lireDouble(Scanner sc) {
    try {
        return Double.parseDouble(sc.nextLine().trim().replace(',', '.'));
    } catch (NumberFormatException ex) {
        return -1;
    }
}
}





