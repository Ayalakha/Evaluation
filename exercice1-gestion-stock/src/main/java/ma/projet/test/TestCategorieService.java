package ma.projet.test;

import ma.projet.classes.Categorie;
import ma.projet.service.CategorieService;
import ma.projet.util.HibernateUtil;

public class TestCategorieService {

    public static void main(String[] args) {
        CategorieService service = new CategorieService();

        System.out.println("== create ==");
        Categorie c1 = new Categorie("PC", "Ordinateurs");
        Categorie c2 = new Categorie("IM", "Imprimantes");
        System.out.println("create PC : " + service.create(c1));
        System.out.println("create IM : " + service.create(c2));

        System.out.println("== findAll ==");
        service.findAll().forEach(System.out::println);

        System.out.println("== findById(" + c1.getId() + ") ==");
        System.out.println(service.findById(c1.getId()));

        System.out.println("== update ==");
        c2.setLibelle("Imprimantes et scanners");
        System.out.println("update : " + service.update(c2));
        System.out.println(service.findById(c2.getId()));

        System.out.println("== delete ==");
        System.out.println("delete IM : " + service.delete(c2));
        service.findAll().forEach(System.out::println);

        HibernateUtil.shutdown();
    }
}
