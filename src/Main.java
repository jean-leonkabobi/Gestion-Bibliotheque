public class Main {
    public static void main(String[] args) {
        System.out.println("=== TEST COMPLET BIBLIOTHÈQUE ===\n");

        Bibliotheque biblio = new Bibliotheque();

        // Ajout de livres
        biblio.ajouterLivre(new Livre("1984", "George Orwell", "001"));
        biblio.ajouterLivre(new Livre("La Ferme des Animaux", "George Orwell", "002"));
        biblio.ajouterLivre(new LivreNumerique("Clean Code", "Robert Martin", "003", "PDF"));
        biblio.ajouterLivre(new Livre("Le Petit Prince", "Antoine de Saint-Exupéry", "004"));

        System.out.println("\n=== AFFICHAGE INITIAL ===");
        biblio.afficherTousLesLivres();

        System.out.println("\n=== RECHERCHE 'orwell' ===");
        biblio.rechercherParTitre("orwell");

        System.out.println("\n=== EMPRUNT ISBN 001 ===");
        biblio.emprunterLivre("001");

        System.out.println("\n=== AFFICHAGE APRÈS EMPRUNT ===");
        biblio.afficherTousLesLivres();

        System.out.println("\n=== SUPPRESSION ISBN 004 ===");
        biblio.supprimerLivre("004");

        System.out.println("\n=== AFFICHAGE FINAL ===");
        biblio.afficherTousLesLivres();

        System.out.println("\n=== TEST DE SUPPRESSION NON EXISTANT ===");
        biblio.supprimerLivre("999");
    }
}


//Encore une autre