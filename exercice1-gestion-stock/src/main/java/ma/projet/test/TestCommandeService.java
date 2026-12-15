package ma.projet.test;

import ma.projet.classes.Commande;
import ma.projet.service.CommandeService;
import ma.projet.util.HibernateUtil;

import static ma.projet.util.DateUtil.date;

public class TestCommandeService {

    public static void main(String[] args) {
        CommandeService service = new CommandeService();

        System.out.println("== create ==");
        Commande c1 = new Commande(date("14/03/2013"));
        Commande c2 = new Commande(date("01/04/2013"));
        System.out.println("create : " + service.create(c1));
        System.out.println("create : " + service.create(c2));

        System.out.println("== findAll ==");
        service.findAll().forEach(System.out::println);

        System.out.println("== update ==");
        c2.setDate(date("02/04/2013"));
        System.out.println("update : " + service.update(c2));
        System.out.println(service.findById(c2.getId()));

        System.out.println("== delete ==");
        System.out.println("delete : " + service.delete(c2));
        service.findAll().forEach(System.out::println);

        HibernateUtil.shutdown();
    }
}
