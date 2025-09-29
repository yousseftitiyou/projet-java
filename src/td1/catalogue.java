package td1;

public class catalogue {
    private livre[] livres;
    private int nombreLivres;
    private static final int TAILLE_MAX = 100;

    public catalogue() {
        livres = new livre[TAILLE_MAX];
        nombreLivres = 0;
    }

    public boolean ajouterLivre(livre livre) {
        if (nombreLivres < TAILLE_MAX) {
            livres[nombreLivres++] = livre;
            return true;
        }
        return false;
    }

    public livre rechercher(String titre) {
        for (int i = 0; i < nombreLivres; i++) {
            if (livres[i].getTitre().equalsIgnoreCase(titre)) {
                return livres[i];
            }
        }
        return null;
    }

    public livre rechercher(String titre, String auteur) {
        for (int i = 0; i < nombreLivres; i++) {
            if (livres[i].getTitre().equalsIgnoreCase(titre) &&
                livres[i].getAuteur().equalsIgnoreCase(auteur)) {
                return livres[i];
            }
        }
        return null;
    }

    public livre[] rechercher(int annee) {
        int count = 0;
        for (int i = 0; i < nombreLivres; i++) {
            if (livres[i].getAnneePublication() == annee) count++;
        }
        livre[] result = new livre[count];
        int idx = 0;
        for (int i = 0; i < nombreLivres; i++) {
            if (livres[i].getAnneePublication() == annee) result[idx++] = livres[i];
        }
        return result;
    }

    public void afficherLivresDisponibles() {
        for (int i = 0; i < nombreLivres; i++) {
            if (livres[i].isDisponible()) {
                System.out.println(livres[i]);
            }
        }
    }
}
