package techstoretp4;

public class personne {
	private String cin;
	private String nom;
	private String prenom;
	private  adresse adresse;

public personne(String cin,String nom,String prenom,adresse adresse) {
	this.cin=cin;
	this.nom=nom;
	this.prenom=prenom;
	this.adresse=adresse;
}
public personne(String cin,String nom,String prenom,String gouvernorat,int codePostal) {
	this.cin=cin;
	this.nom=nom;
	this.prenom=prenom;
	this.adresse= new adresse(gouvernorat,codePostal);
}
public String setcin(String cin) {	
	return cin;
}	
public String getcin() {
	return cin;
}
public String getnom() {
	return nom;
}
public String getprenom() {
	return prenom;
}
public adresse getadresse() {
	return adresse;
}
public void setnom(String nom) {
    this.nom = nom;
}
public void setprenom(String prenom) {
    this.prenom = prenom;
}
public void setadresse(adresse adresse) {
    this.adresse = adresse;
}
public String toString() {
	return "cin=" + cin + ", nom=" + nom + ", prenom=" + prenom + ", " + adresse.toString();
}
}