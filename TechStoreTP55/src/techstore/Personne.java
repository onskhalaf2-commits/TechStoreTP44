package techstore;

public class Personne {
    private String nom;
    private int age;
    private String telephone;

    public Personne(String nom, int age) {
        this.nom = nom;
        this.age = age;
    }

    public Personne(String nom, int age, String telephone) {
        this.nom = nom;
        this.age = age;
        this.telephone = telephone;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    @Override
    public String toString() {
        String res = "Nom: " + nom + ", âge : " + age;
        if (telephone != null) {
            res += ", téléphone : " + telephone;
        }
        return res;
    }
}