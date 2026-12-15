package ma.projet.service;

import ma.projet.classes.Employe;
import ma.projet.classes.Projet;
import ma.projet.classes.Tache;
import ma.projet.dao.IDao;
import ma.projet.util.DateUtil;

import java.util.List;

public class EmployeService extends AbstractService<Employe> implements IDao<Employe> {

    public EmployeService() {
        super(Employe.class);
    }

    // ---------------------------------------------------------------- Taches realisees par un employe

    public List<Tache> findTachesRealisees(Employe employe) {
        return executerLecture(session -> session.createQuery(
                        "select et.tache from EmployeTache et where et.employe.id = :id "
                                + "order by et.dateDebutReelle", Tache.class)
                .setParameter("id", employe.getId())
                .list());
    }

    public void afficherTachesRealisees(Employe employe) {
        System.out.println("Taches realisees par " + employe.getPrenom() + " " + employe.getNom() + " :");
        System.out.printf("%-5s %-15s %-20s %s%n", "Num", "Nom", "Projet", "Prix");
        for (Tache t : findTachesRealisees(employe)) {
            System.out.printf("%-5d %-15s %-20s %s DH%n",
                    t.getId(), t.getNom(), t.getProjet().getNom(), DateUtil.montant(t.getPrix()));
        }
    }

    // ---------------------------------------------------------------- Projets geres par un employe

    public List<Projet> findProjetsGeres(Employe employe) {
        return executerLecture(session -> session.createQuery(
                        "from Projet p where p.chefProjet.id = :id order by p.dateDebut", Projet.class)
                .setParameter("id", employe.getId())
                .list());
    }

    public void afficherProjetsGeres(Employe employe) {
        System.out.println("Projets geres par " + employe.getPrenom() + " " + employe.getNom() + " :");
        System.out.printf("%-5s %-20s %-12s %s%n", "Num", "Nom", "Date debut", "Date fin");
        for (Projet p : findProjetsGeres(employe)) {
            System.out.printf("%-5d %-20s %-12s %s%n",
                    p.getId(), p.getNom(), DateUtil.court(p.getDateDebut()), DateUtil.court(p.getDateFin()));
        }
    }
}
