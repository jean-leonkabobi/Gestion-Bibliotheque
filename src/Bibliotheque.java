import java.util.ArrayList;
public class Bibliotheque {

    //Attribut de liste de livre
    private ArrayList<Livre>livres;

    //constructeur
    public Bibliotheque () {
        this.livres = new ArrayList<>();
    }

    //AjouterUnLivre
    public void ajouterLivre(Livre livre) {
        this.livres.add(livre);
        System.out.println("Livre ajouté à la bibliotheque !");
    }


    //Afficher tous les livres
    public void afficherTousLesLivres() {
        System.out.println("=== LISTE DES LIVRES (" + livres.size() + ") ===");
        for(Livre livre : livres) {
            livre.afficherDetails();
            System.out.println("---");
        }
    }

    //Recherche par titre
    public void rechercherParTitre(String titreRecherche) {
        System.out.println("=== RECHERCHE : '" +  titreRecherche + "' ===");
        boolean trouve = false;

        for (Livre livre : livres) {
            if (livre.getTitre().toLowerCase().contains(titreRecherche.toLowerCase()))
            {
                livre.afficherDetails();
                trouve = true;
                System.out.println("Livre trouvé !");
            }
        }
        if (!trouve) {
            System.out.println("Aucun livre trouvé avec ce titre.");
        }
    }

    //Emprunter Livre
    public void emprunterLivre(String isbn) {
        for (Livre livre : livres) {
            if (livre.getIsbn().equals(isbn)){
                livre.setEstEmprunte(true);
                return;
            }
        }
        System.out.println("Livre avec ISBN" + isbn + "non trouvé");
    }

    //Supprimer Livre
    public void supprimerLivre(String isbn) {
        for (int i = 0; i < livres.size(); i++) {
            if (livres.get(i).getIsbn().equals(isbn)) {
                livres.remove(i);
                System.out.println("Livre avec ISBN" + isbn + "supprimé !");
                return;
            }
        }
        System.out.println("Livre avec ISBN" + isbn + "non trouvé.");
    }
}


//Une modif
