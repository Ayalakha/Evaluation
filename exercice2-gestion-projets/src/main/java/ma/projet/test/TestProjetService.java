package ma.projet.test;

import ma.projet.classes.Projet;
import ma.projet.service.ProjetService;
import ma.projet.util.HibernateUtil;

import static ma.projet.util.DateUtil.date;

public class TestProjetService {

    public static void main(String[] args) {
        JeuDeDonnees d = new JeuDeDonnees();
        ProjetService service = new ProjetService();

        System.out.println("== CRUD ==");
        Projet p = new Projet("Application mobile", date("01/09/2013"), date("31/12/2013"), d.bennani);
        System.out.println("create : " + service.create(p));
        p.setNom("Application mobile v2");
        System.out.println("update : " + service.update(p) + " -> " + service.findById(p.getId()));
        System.out.println("delete : " + service.delete(p));
        service.findAll().forEach(System.out::println);

        System.out.println();
        System.out.println("== 1. Taches planifiees pour un projet ==");
        service.afficherTachesPlanifiees(d.gestionStock);

        System.out.println();
        System.out.println("== 2. Taches realisees avec les dates reelles ==");
        service.afficherTachesRealisees(d.gestionStock);

        HibernateUtil.shutdown();
    }
}
