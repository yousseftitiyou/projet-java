package td1;

public class livre {
	private String titre;
	private String auteur;
	private String isbn;
	private String genre;
	private boolean disponible;
	private int anneePublication;
	
	public livre( String titre, String auteur, String isbn, String genre, int anneePublication) {
		this.titre=titre;
		this.auteur=auteur;
		this.isbn=isbn;
		this.genre=genre;
		this.anneePublication=anneePublication;
		this.disponible=true;
}

	public String getTitre() { return titre; }
	public String getAuteur() { return auteur; }
	public String getIsbn() { return isbn; }
	public String getGenre() { return genre; }
	public boolean isDisponible() { return disponible; }
	public int getAnneePublication() { return anneePublication; }
	
	public void setTitre(String titre) { this.titre = titre; }
	public void setAuteur(String auteur) { this.auteur = titre; }
	public void setIsbn(String isbn) { this.isbn = isbn; }
	public void setGenre(String genre) { this.genre = genre; }
	public void setAnneePublication(int anneePublication) { this.anneePublication = anneePublication; }
	
	public String toString() {
		return titre + "-"+ auteur + "(" + anneePublication + ") - " + "genre: " + genre +" - :"+(disponible ? "oui" : "non");
		
	}

	public boolean emprunter() {
		// TODO Auto-generated method stub
		return false;
	}}

	