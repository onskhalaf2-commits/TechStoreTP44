package techstoretp4;

public class adresse {
	private String gouvernorat;
	private int codePostal;
	public adresse(String gouvernorat,int codePostal) {
		this.gouvernorat=gouvernorat;
		this. codePostal= codePostal;
	}
    public String getgouvernorat() {
    	return gouvernorat;
    }
    public void setGouvernorat(String gouvernorat) {
        this.gouvernorat = gouvernorat;
    }
    public float getcodePostal() {
    	return codePostal;
    }
    public void setcodePostal(int codePostal ) {
        this.codePostal = codePostal;
    }
    public String toString() {
    	return "adresse [gouvernorat=" + gouvernorat+" ,codePostal=" +codePostal +"]";
    }
}

