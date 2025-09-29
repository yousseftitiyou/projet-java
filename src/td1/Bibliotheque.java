package td1;

public class Bibliotheque {
    private catalogue catalogue;
    private Utilisateur[] utilisateurs;
    private int nombreUtilisateurs;
    private static final int MAX_UTILISATEURS = 50;

    public Bibliotheque() {
        this.catalogue = new catalogue();
        this.utilisateurs = new Utilisateur[MAX_UTILISATEURS];
        this.nombreUtilisateurs = 0;
    }

    public catalogue getCatalogue() { return catalogue; }

    public boolean inscrireUtilisateur(Utilisateur utilisateur) {
        if (nombreUtilisateurs < MAX_UTILISATEURS) {
            utilisateurs[nombreUtilisateurs++] = utilisateur;
            return true;
        }
        return false;
    }

    public boolean effectuerEmprunt(String numeroId, String titreLivre) {
        Utilisateur utilisateur = null;
        for (int i = 0; i < nombreUtilisateurs; i++) {
            if (utilisateurs[i].getNumeroId().equals(numeroId)) {
                utilisateur = utilisateurs[i];
                break;
            }
        }
        if (utilisateur == null) {
            System.out.println("Utilisateur non trouvé");
            return false;
        }
        livre livre = catalogue.rechercher(titreLivre);
        if (livre == null) {
            System.out.println("Livre non trouvé");
            return false;
        }
        return utilisateur.emprunterLivre(livre);
    }

    public void afficherStatistiquesEmprunts() {
        int empruntsEtudiants = 0, empruntsProfesseurs = 0;
        for (int i = 0; i < nombreUtilisateurs; i++) {
            if (utilisateurs[i] instanceof Etudiant) {
                empruntsEtudiants += utilisateurs[i].getNombreEmprunts();
            } else if (utilisateurs[i] instanceof Professeur) {
                empruntsProfesseurs += utilisateurs[i].getNombreEmprunts();
            }
        }
        System.out.println("Emprunts étudiants : " + empruntsEtudiants);
        System.out.println("Emprunts professeurs : " + empruntsProfesseurs);
    }

    public void afficherTousLesUtilisateurs() {
        for (int i = 0; i < nombreUtilisateurs; i++) {
            System.out.println(utilisateurs[i]);
        }
    }
}
