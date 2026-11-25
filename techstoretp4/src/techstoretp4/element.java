package techstoretp4;

public class element {
    private article article;
    private long quantite;
    public element(article article, long quantite) {
        this.article = article;
        setQuantite(quantite);
    }

    public element(String nom, double prix, long quantite) {
        this.article = new article(nom, prix);
        setQuantite(quantite);
    }
    public article getArticle() {
        return article;
    }

    public long getQuantite() {
        return quantite;
    }

    public String getReferencearticle() {
        return article.getReference();
    }

    public String getnomarticle() {
        return article.getnom();
    }

    public double getprixarticle() {
        return article.getprix();
    }
    public void setarticle(article article) {
        this.article = article;
    }

    public void setQuantite(long quantite) {
        if (quantite >= 0) {
            this.quantite = quantite;
        } else {
            this.quantite = 0;
        }
    }
    public void incrementerQuantite(long qte) {
        if (qte > 0) {
            this.quantite += qte;
        }
    }
    public void decrementerQuantite(long qte) {
        if (qte > 0 && qte <= this.quantite) {
            this.quantite -= qte;
        } else {
            System.out.println("Erreur : Quantité insuffisante ou invalide !");
        }
    }
    public void modifier(String nouveaunom, double nouveauprix, long nouvelleQuantite) {
        this.article = new article(nouveaunom, nouveauprix);
        setQuantite(nouvelleQuantite);
    }

    public boolean equals(String reference) {
        return this.article.getReference().equalsIgnoreCase(reference);
    }

    public boolean equals(article art) {
        if (art == null) return false;
        return this.article.getReference().equalsIgnoreCase(art.getReference());
    }

    public String toString() {
        return "element [article=" + article.toString() + ", quantite=" + quantite + "]";
    }
}