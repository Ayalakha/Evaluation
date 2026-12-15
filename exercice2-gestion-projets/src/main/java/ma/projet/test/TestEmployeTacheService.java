package ma.projet.test;

import ma.projet.classes.EmployeTache;
import ma.projet.service.EmployeTacheService;
import ma.projet.util.HibernateUtil;

import static ma.projet.util.DateUtil.court;
import static ma.projet.util.DateUtil.date;

public class TestEmployeTacheService {

    public static void main(String[] args) {
        JeuDeDonnees d = new JeuDeDonnees();
        EmployeTacheService service = new EmployeTacheService();

        System.out.println("== create (Alami realise la tache Tests) ==");
        EmployeTache et = new EmployeTache(d.alami, d.tests, date("02/05/2013"), date("14/05/2013"));
        System.out.println("create : " + service.create(et));

        System.out.println("== findAll ==");
        for (EmployeTache x : service.findAll()) {
            System.out.println(x.getEmploye().getNom() + " -> " + x.getTache().getNom()
                    + " du " + court(x.getDateDebutReelle()) + " au " + court(x.getDateFinReelle()));
        }

        System.out.println("== update ==");
        et.setDateFinReelle(date("16/05/2013"));
        System.out.println("update : " + service.update(et));
        System.out.println(service.findById(d.alami.getId(), d.tests.getId()));

        System.out.println("== delete ==");
        System.out.println("delete : " + service.delete(et));
        System.out.println("apres suppression : " + service.findById(d.alami.getId(), d.tests.getId()));

        HibernateUtil.shutdown();
    }
}
