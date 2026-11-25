package techstoretp4;

public class article {
		private static int compteurid=0;
		private int id;
		private String nom;
		private String reference;
		private double prix;
	public article(String nom,double prix)	 {
		this.id=++compteurid;
		this.nom=nom;
		this.prix=prix;
		this.reference=genererReference(nom,this.id);	
	}
	private String genererReference(String nomarticle, int idarticle) {
		String debut;
		if(nom.length()>=3) {
			debut=nom.substring(0,3).toUpperCase();
			
		}
		else {
			debut=nom.toUpperCase();
		}
		return debut + id;
	}
	public int getid() {
        return id;
    }
	public String getReference() {
        return reference;
    }

    public String getnom() {
        return nom;
    }

    public double getprix() {
        return prix;
    }

    
    public void setReference(String reference) {
        this.reference = reference;
    }

    public void setnom(String nom) {
        this.nom = nom;
        this.reference = genererReference(nom, this.id); 
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public void modifier(String nouveaunom) {
        setnom(nouveaunom);
    }

    public void modifier(String nouveaunom, double nouveauprix) {
        setnom(nouveaunom);
        this.prix = nouveauprix;
    }

    public String toString() {
        return "id=" + id + ", nom=" + nom + ", reference=" + reference + ", prix=" + prix;
    }

}