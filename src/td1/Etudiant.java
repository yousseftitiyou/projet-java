package td1;

public class Etudiant extends Utilisateur {
    private String niveauEtude;

    public Etudiant(String nom, String prenom, String numeroId, String niveauEtude) {
        super(nom, prenom, numeroId);
        this.niveauEtude = niveauEtude;
    }

    @Override
    public boolean peutEmprunter() {
        return nombreEmprunts < 3;
    }

    @Override
    public int getLimiteEmprunt() {
        return 3;
    }

    @Override
    public String toString() {
        return "Etudiant: " + super.toString() + " | Niveau: " + niveauEtude;
    }
}