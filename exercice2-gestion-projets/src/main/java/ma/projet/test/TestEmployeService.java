package ma.projet.test;

import ma.projet.classes.Employe;
import ma.projet.service.EmployeService;
import ma.projet.util.HibernateUtil;

public class TestEmployeService {

    public static void main(String[] args) {
        JeuDeDonnees d = new JeuDeDonnees();
        EmployeService service = new EmployeService();

        System.out.println("== CRUD ==");
        Employe e = new Employe("DAOUDI", "Nadia", "0644444444");
        System.out.println("create : " + service.create(e));
        e.setTelephone("0655555555");
        System.out.println("update : " + service.update(e) + " -> " + service.findById(e.getId()));
        System.out.println("delete : " + service.delete(e));
        service.findAll().forEach(System.out::println);

        System.out.println();
        System.out.println("== 1. Taches realisees par un employe ==");
        service.afficherTachesRealisees(d.bennani);
        System.out.println();
        service.afficherTachesRealisees(d.chakir);

        System.out.println();
        System.out.println("== 2. Projets geres par un employe ==");
        service.afficherProjetsGeres(d.alami);

        HibernateUtil.shutdown();
    }
}
