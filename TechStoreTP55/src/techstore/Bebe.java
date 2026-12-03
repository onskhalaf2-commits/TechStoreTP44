package techstore;

public class Bebe extends Personne {
    private boolean porteCouche;

    public Bebe(String nom, int age, boolean porteCouche) {
        super(nom, age);
        this.porteCouche = porteCouche;
    }

    public Bebe(String nom, int age, String telephone, boolean porteCouche) {
        super(nom, age, telephone);
        this.porteCouche = porteCouche;
    }

    public boolean isPorteCouche() {
        return porteCouche;
    }

    public void setPorteCouche(boolean porteCouche) {
        this.porteCouche = porteCouche;
    }

    @Override
    public String toString() {
        return super.toString() + ", porte une couche : " + porteCouche;
    }
}