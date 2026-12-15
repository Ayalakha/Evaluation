package ma.projet.test;

import ma.projet.classes.Tache;
import ma.projet.service.TacheService;
import ma.projet.util.HibernateUtil;

import static ma.projet.util.DateUtil.date;

public class TestTacheService {

    public static void main(String[] args) {
        JeuDeDonnees d = new JeuDeDonnees();
        TacheService service = new TacheService();

        System.out.println("== CRUD ==");
        Tache t = new Tache("Deploiement", date("01/06/2013"), date("10/06/2013"), 700, d.gestionStock);
        System.out.println("create : " + service.create(t));
        t.setPrix(750);
        System.out.println("update : " + service.update(t) + " -> " + service.findById(t.getId()));
        System.out.println("delete : " + service.delete(t));
        service.findAll().forEach(System.out::println);

        System.out.println();
        System.out.println("== 1. Taches dont le prix > 1000 DH (requete nommee) ==");
        service.afficherTachesPrixSuperieurA1000();

        System.out.println();
        System.out.println("== 2. Taches realisees entre deux dates ==");
        service.afficherTachesRealiseesEntreDates(date("01/03/2013"), date("30/04/2013"));

        HibernateUtil.shutdown();
    }
}
