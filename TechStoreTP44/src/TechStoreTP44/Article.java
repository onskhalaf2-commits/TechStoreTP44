package TechStoreTP44;


public class Article {
    private static int compteur = 0;

    private int id;
    private String nom;
    private String reference;
    private double prix;

    public Article(String nom, double prix) {
        compteur++;
        this.id = compteur;
        this.nom = nom;
        this.prix = prix;
        genererReference();
    }

    private void genererReference() {
        String sansEspaces = nom.replace(" ", "");
        String lettres = "";
        for (int i = 0; i < sansEspaces.length(); i += 5) {
            lettres += sansEspaces.charAt(i);
        }
        reference = lettres + id;
    }

    public int getId() {
        return id;
    }

    public String getReference() {
        return reference;
    }

    public String getNom() {
        return nom;
    }

    public double getPrix() {
        return prix;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public void setNom(String nom) {
        this.nom = nom;
        genererReference();
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public void modifier(String nom) {
        setNom(nom);
    }

    public void modifier(String nom, double prix) {
        this.prix = prix;
        setNom(nom);
    }

    @Override
    public String toString() {
        return "id=" + id + ", nom=" + nom + ", reference=" + reference + ", prix=" + prix;
    }
}
