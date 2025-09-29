package td1;

public class Professeur extends Utilisateur {
    private String departement;
    private boolean estTitulaire;

    public Professeur(String nom, String prenom, String numeroId, String departement, boolean estTitulaire) {
        super(nom, prenom, numeroId);
        this.departement = departement;
        this.estTitulaire = estTitulaire;
    }

    @Override
    public boolean peutEmprunter() {
        return nombreEmprunts < getLimiteEmprunt();
    }

    @Override
    public int getLimiteEmprunt() {
        return estTitulaire ? 10 : 5;
    }

    @Override
    public String toString() {
        return "Professeur: " + super.toString() + " | Dept: " + departement +
               " | Titulaire: " + estTitulaire;
    }
}
