public class Acteur implements InActeur {
    private String nom;
    public ArticleL a;

    public Acteur(String nom, ArticleL a) {
        this.nom = nom;
        this.a=a;
    }
     public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    @Override
    public void update(InterfaceArticle article, double seuil) {
        if (article.getPrix() > seuil) {
            System.out.println(nom + " Le prix de l'article est " + article.getPrix() + " et depasse le seuil: " + seuil);
        } else {
            System.out.println( nom +" Prix acceptable: " + article.getPrix());
        }
    }
}