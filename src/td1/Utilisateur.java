package td1;

public abstract class Utilisateur {
    protected String nom;
    protected String prenom;
    protected String numeroId;
    protected livre[] livresEmpruntes;
    protected int nombreEmprunts;

    public Utilisateur(String nom, String prenom, String numeroId) {
        this.nom = nom;
        this.prenom = prenom;
        this.numeroId = numeroId;
        this.livresEmpruntes = new livre[20];
        this.nombreEmprunts = 0;
    }

    public String getNumeroId() { return numeroId; }
    public int getNombreEmprunts() { return nombreEmprunts; }

    public abstract boolean peutEmprunter();
    public abstract int getLimiteEmprunt();

    public boolean emprunterLivre(livre livre) {
        if (!peutEmprunter()) {
            System.out.println(nom + " a atteint sa limite d'emprunts !");
            return false;
        }
        if (!livre.isDisponible()) {
            System.out.println("Livre déjà emprunté !");
            return false;
        }
        if (livre.emprunter()) {
            livresEmpruntes[nombreEmprunts++] = livre;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return nom + " " + prenom + " (ID: " + numeroId + ")";
    }
}