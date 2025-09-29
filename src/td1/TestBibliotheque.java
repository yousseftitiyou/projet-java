package td1;

public class TestBibliotheque {
    public static void main(String[] args) {
        Bibliotheque biblio = new Bibliotheque();

        // Ajouter des livres
        biblio.getCatalogue().ajouterLivre(new livre("Java", "James Gosling", "123", "Informatique", 1995));
        biblio.getCatalogue().ajouterLivre(new livre("Harry Potter", "J.K. Rowling", "456", "Fantaisie", 1997));
        biblio.getCatalogue().ajouterLivre(new livre("Le Petit Prince", "Saint-Exupéry", "789", "Conte", 1943));
        biblio.getCatalogue().ajouterLivre(new livre("Clean Code", "Robert Martin", "321", "Informatique", 2008));
        biblio.getCatalogue().ajouterLivre(new livre("L'Étranger", "Albert Camus", "654", "Roman", 1942));

        // Créer utilisateurs
        Etudiant e1 = new Etudiant("Ali", "Karim", "E001", "Licence");
        Etudiant e2 = new Etudiant("Sara", "Ben", "E002", "Master");
        Professeur p1 = new Professeur("Hassan", "Omar", "P001", "Maths", true);
        Professeur p2 = new Professeur("Mouna", "Fatima", "P002", "Physique", false);

        biblio.inscrireUtilisateur(e1);
        biblio.inscrireUtilisateur(e2);
        biblio.inscrireUtilisateur(p1);
        biblio.inscrireUtilisateur(p2);

        // Tester emprunts
        biblio.effectuerEmprunt("E001", "Harry Potter");
        biblio.effectuerEmprunt("E001", "Java");
        biblio.effectuerEmprunt("E001", "Clean Code");

        // Dépasse la limite étudiant
        biblio.effectuerEmprunt("E001", "Le Petit Prince");

        // Prof emprunte
        biblio.effectuerEmprunt("P001", "Le Petit Prince");

        // Statistiques
        biblio.afficherStatistiquesEmprunts();

        // Affichage utilisateurs
        biblio.afficherTousLesUtilisateurs();

        // Livres disponibles
        System.out.println("\nLivres disponibles :");
        biblio.getCatalogue().afficherLivresDisponibles();
    }
}
