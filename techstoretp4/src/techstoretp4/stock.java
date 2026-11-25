package techstoretp4;


import java.util.ArrayList;

public class stock {
    private ArrayList<element> articleList;

    public stock() {
        articleList = new ArrayList<>();
    }

    public stock(ArrayList<element> articleList) {
        this.articleList = articleList;
    }

    public stock(ArrayList<String> noms, ArrayList<Double> prix, ArrayList<Long> quantites) {
        articleList = new ArrayList<>();
        int n = Math.min(noms.size(), Math.min(prix.size(), quantites.size()));
        for (int i = 0; i < n; i++) {
            articleList.add(new element(noms.get(i), prix.get(i), quantites.get(i)));
        }
    }

    public ArrayList<element> getArticleList() {
        return articleList;
    }

    public int getArticleNb() {
        return articleList.size();
    }

    public void setArticleList(ArrayList<element> articleList) {
        this.articleList = articleList;
    }

    public void ajouterArticle(Article article, long quantite) {
        articleList.add(new Element(article, quantite));
    }

    public void ajouterArticle(String nom, double prix, long quantite) {
        articleList.add(new element(nom, prix, quantite));
    }

    public element trouverArticle(String reference) {
        for (element e : articleList) {
            if (e.equals(reference)) {
                return e;
            }
        }
        return null;
    }

    public boolean modifierArticle(String reference, String nom, double prix, long quantite) {
        element e = trouverArticle(reference);
        if (e == null || prix < 0 || quantite < 0) {
            return false;
        }
        e.modifier(nom, prix, quantite);
        return true;
    }

    public boolean supprimerArticle(String reference) {
        element e = trouverArticle(reference);
        if (e == null) {
            return false;
        }
        return articleList.remove(e);
    }

    public boolean incrementerQuantiteArticle(String reference, long q) {
        element e = trouverArticle(reference);
        return e != null && e.incrementerQuantite(q);
    }

    public boolean decrementerQuantiteArticle(String reference, long q) {
        element e = trouverArticle(reference);
        return e != null && e.decrementerQuantite(q);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (element e : articleList) {
            sb.append(e).append("\n");
        }
        return sb.toString();
    }
}