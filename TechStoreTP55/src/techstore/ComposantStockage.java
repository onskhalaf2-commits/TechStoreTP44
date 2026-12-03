package techstore;

public class ComposantStockage extends Article implements Garantissable {
    private int capacite;

    public ComposantStockage(int id, String nom, String reference, double prix, int capacite) {
        super(id, nom, reference, prix);
        this.capacite = capacite;
    }

    public ComposantStockage(int id, String nom, double prix, int capacite) {
        this(id, nom, "REF-" + id, prix, capacite);
    }

    public int getCapacite() {
        return capacite;
    }

    public void setCapacite(int capacite) {
        this.capacite = capacite;
    }

    @Override
    public int garantirAppareil() {
        if (capacite <= 500) {
            return 1;
        }
        return 2;
    }

    @Override
    public String toString() {
        return super.toString() + ", capacite=" + capacite + " Go, garantie=" + garantirAppareil() + " ans";
    }
}