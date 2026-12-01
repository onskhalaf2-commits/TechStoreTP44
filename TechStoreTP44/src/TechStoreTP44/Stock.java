package TechStoreTP44;

import java.util.ArrayList;

public class Stock {
    private ArrayList<Element> articleList;

    public Stock() {
        articleList = new ArrayList<Element>();
    }

    public Stock(ArrayList<Element> articleList) {
        this.articleList = articleList;
    }

    public Stock(ArrayList<String> noms, ArrayList<Double> prix, ArrayList<Long> quantites) {
        articleList = new ArrayList<Element>();
        for (int i = 0; i < noms.size(); i++) {
            ajouterArticle(noms.get(i), prix.get(i), quantites.get(i));
        }
    }

    public ArrayList<Element> getArticleList() {
        return articleList;
    }

    public int getArticleNb() {
        return articleList.size();
    }

    public void setArticleList(ArrayList<Element> articleList) {
        this.articleList = articleList;
    }

    public void ajouterArticle(Article article, long quantite) {
        articleList.add(new Element(article, quantite));
    }

    public void ajouterArticle(String nom, double prix, long quantite) {
        articleList.add(new Element(nom, prix, quantite));
    }

    public Element trouverArticle(String reference) {
        for (Element e : articleList) {
            if (e.equals(reference)) {
                return e;
            }
        }
        return null;
    }

    public boolean modifierArticle(String reference, String nom, double prix, long quantite) {
        Element e = trouverArticle(reference);
        if (e == null) {
            return false;
        }
        e.modifier(nom, prix, quantite);
        return true;
    }

    public boolean supprimerArticle(String reference) {
        Element e = trouverArticle(reference);
        if (e == null) {
            return false;
        }
        articleList.remove(e);
        return true;
    }

    public boolean incrementerQuantiteArticle(String reference, long q) {
        Element e = trouverArticle(reference);
        if (e == null) {
            return false;
        }
        return e.incrementerQuantite(q);
    }

    public boolean decrementerQuantiteArticle(String reference, long q) {
        Element e = trouverArticle(reference);
        if (e == null) {
            return false;
        }
        return e.decrementerQuantite(q);
    }

    @Override
    public String toString() {
        String s = "";
        for (Element e : articleList) {
            s += e + "\n";
        }
        return s;
    }
}