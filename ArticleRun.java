import java.util.Random;

class ArticleRun {

    public static void main(String[] args) throws InterruptedException {
        ArticleL a = new ArticleL(100);
        ArticleL a1 = new ArticleL(300);
        ArticleL a2 = new ArticleL(400);

        InActeur acteur1 = new Acteur("Acteur1", a);
        InActeur acteur2 = new Acteur("Acteur2", a1);
        InActeur acteur3 = new Acteur("Acteur3", a2);

        Random random = new Random();
        while (true) {
            int nombre = random.nextInt(2);
            if (nombre == 0) {
                a.plusCher();
                System.out.println("Nouveau prix de a : " + a.getPrix());
                a.notifierObservateurs();
            } else {
                a2.moinsCher();
                System.out.println("Nouveau prix de a2 : " + a2.getPrix());
                a2.notifierObservateurs();
            }
            Thread.sleep(3000);
        }
    }
}