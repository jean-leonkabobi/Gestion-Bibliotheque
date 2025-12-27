public class LivreNumerique extends Livre{
    private String format;

    public LivreNumerique(String titre, String auteur, String isbn, String format){
        super(titre, auteur, isbn);
        this.format=format;
    }

    public String getFormat() {
        return this.format;
    }

    public void setFormat (String format) {
        this.format=format;
    }

    @Override
    public void afficherDetails() {
        super.afficherDetails();

        System.out.println("Format : " + this.format);
    }
}


//Autre modif