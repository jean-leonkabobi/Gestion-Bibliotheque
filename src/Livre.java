public class Livre {
    //Les attributs privé
    private String titre;
    private String auteur;
    private String isbn;
    private boolean estEmprunte;

    //Les constructeurs
    public Livre () {
        this.titre = "";
        this.auteur = "";
        this.isbn = "";
        this.estEmprunte = false;
    }

    public Livre (String titre, String auteur, String isbn) {
        this.titre = titre;
        this.auteur = auteur;
        this.isbn = isbn;
        this.estEmprunte = false;
    }

    //Mes Getters
    public String getTitre (){
        return this.titre;
    }

    public String getAuteur (){
        return this.auteur;
    }

    public String getIsbn (){
        return this.isbn;
    }

    public boolean getEstEmprunte (){
        return this.estEmprunte;
    }

    //Mes Setters
    public void setTitre(String titre){
        this.titre = titre;
    }

    public void setAuteur(String auteur){
        this.auteur = auteur;
    }

    public void setIsbn (String isbn) {
        if (isbn ==null || isbn.trim().isEmpty()) {
            System.out.println("Erreur : ISBN ne peut pas être vide");
        }else {
            this.isbn = isbn;
        }
    }

    public void setEstEmprunte(boolean nouvelleValeur) {
        if (nouvelleValeur){
            if (this.estEmprunte) {
                System.out.println("Erreur : Ce livre est déjà emprunté !");
            }
        }
        else {
            this.estEmprunte = true;
            System.out.println("Livre emprunté avec succès ");
        }
    }

    //Message d'affichage
    public void afficherDetails() {
        System.out.println("===== Détails du livre =====");
        System.out.println("Titre : " + this.titre);
        System.out.println("Auteur : " + this.auteur);
        System.out.println("ISBN : " + this.isbn);

        if (this.estEmprunte) {
            System.out.println("Statut : Emprunté");
        } else {
            System.out.println("Statut : Disponible");
        }
    }
}


//Fichier.txt
