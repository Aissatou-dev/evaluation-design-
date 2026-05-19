import java.util.ArrayList;
class ArticleL implements InterfaceArticle {
    private double prix;
    private ArrayList<Acteur> observateurs = new ArrayList<>();

    public ArticleL(double prix){
        this.prix= prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
        notifierObservateurs();
    }

    public void notifierObservateurs() {
        for (Acteur observateur : observateurs) {
            observateur.update(this, 100.0);  
        }
    }
    public double getPrix() {
        return prix;
    }
    public double plusCher() {
        System.out.println("Le prix de l'article est plus cher: " + prix);
        return prix+=100;
        
    }
    public double moinsCher() {
        System.out.println("Le prix de l'article est moins cher: " + prix);
        return prix-=100;
        
    }
}