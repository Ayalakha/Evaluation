package ma.projet.test;

import ma.projet.classes.Employe;
import ma.projet.classes.EmployeTache;
import ma.projet.classes.Projet;
import ma.projet.classes.Tache;
import ma.projet.service.EmployeService;
import ma.projet.service.EmployeTacheService;
import ma.projet.service.ProjetService;
import ma.projet.service.TacheService;

import static ma.projet.util.DateUtil.date;

/** Insere un jeu de donnees commun aux programmes de test. */
public class JeuDeDonnees {

    public final Employe alami, bennani, chakir;
    public final Projet gestionStock, siteWeb;
    public final Tache analyse, conception, developpement, tests, maquette, integration;

    public JeuDeDonnees() {
        EmployeService es = new EmployeService();
        ProjetService ps = new ProjetService();
        TacheService ts = new TacheService();
        EmployeTacheService ets = new EmployeTacheService();

        alami = new Employe("ALAMI", "Ahmed", "0611111111");
        bennani = new Employe("BENNANI", "Sara", "0622222222");
        chakir = new Employe("CHAKIR", "Youssef", "0633333333");
        es.create(alami);
        es.create(bennani);
        es.create(chakir);

        gestionStock = new Projet("Gestion de stock", date("14/01/2013"), date("30/06/2013"), alami);
        siteWeb = new Projet("Site web", date("01/03/2013"), date("31/07/2013"), alami);
        ps.create(gestionStock);
        ps.create(siteWeb);

        analyse = new Tache("Analyse", date("01/02/2013"), date("15/02/2013"), 800, gestionStock);
        conception = new Tache("Conception", date("01/03/2013"), date("15/03/2013"), 1500, gestionStock);
        developpement = new Tache("Développement", date("01/04/2013"), date("30/04/2013"), 5000, gestionStock);
        tests = new Tache("Tests", date("01/05/2013"), date("15/05/2013"), 1200, gestionStock);
        maquette = new Tache("Maquette", date("05/03/2013"), date("20/03/2013"), 900, siteWeb);
        integration = new Tache("Intégration", date("01/04/2013"), date("30/04/2013"), 2500, siteWeb);
        for (Tache t : new Tache[]{analyse, conception, developpement, tests, maquette, integration}) {
            ts.create(t);
        }

        // Realisations (dates reelles) ; la tache "Tests" n'est pas encore realisee
        ets.create(new EmployeTache(bennani, analyse, date("10/02/2013"), date("20/02/2013")));
        ets.create(new EmployeTache(bennani, conception, date("10/03/2013"), date("15/03/2013")));
        ets.create(new EmployeTache(chakir, developpement, date("10/04/2013"), date("25/04/2013")));
        ets.create(new EmployeTache(bennani, developpement, date("12/04/2013"), date("22/04/2013")));
        ets.create(new EmployeTache(chakir, maquette, date("06/03/2013"), date("18/03/2013")));
        ets.create(new EmployeTache(chakir, integration, date("02/04/2013"), date("05/05/2013")));
    }
}
