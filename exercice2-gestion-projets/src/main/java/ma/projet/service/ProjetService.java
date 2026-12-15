package ma.projet.service;

import ma.projet.classes.Projet;
import ma.projet.classes.Tache;
import ma.projet.dao.IDao;
import ma.projet.util.DateUtil;

import java.util.Date;
import java.util.List;

public class ProjetService extends AbstractService<Projet> implements IDao<Projet> {

    public ProjetService() {
        super(Projet.class);
    }

    // ---------------------------------------------------------------- Taches planifiees

    public List<Tache> findTachesPlanifiees(Projet projet) {
        return executerLecture(session -> session.createQuery(
                        "from Tache t where t.projet.id = :id order by t.dateDebut", Tache.class)
                .setParameter("id", projet.getId())
                .list());
    }

    public void afficherTachesPlanifiees(Projet projet) {
        afficherEntete(projet);
        System.out.println("Liste des tâches planifiées:");
        System.out.printf("%-4s%-15s%-20s%-20s%s%n", "Num", "Nom", "Date Début", "Date Fin", "Prix");
        for (Tache t : findTachesPlanifiees(projet)) {
            System.out.printf("%-4d%-15s%-20s%-20s%s DH%n", t.getId(), t.getNom(),
                    DateUtil.court(t.getDateDebut()), DateUtil.court(t.getDateFin()),
                    DateUtil.montant(t.getPrix()));
        }
    }

    // ---------------------------------------------------------------- Taches realisees (dates reelles)

    /**
     * Une ligne par tache realisee : {id, nom, date debut reelle, date fin reelle}.
     * Si plusieurs employes ont travaille sur la meme tache, on garde la plus
     * petite date de debut et la plus grande date de fin.
     */
    public List<Object[]> findTachesRealisees(Projet projet) {
        return executerLecture(session -> session.createQuery(
                        "select t.id, t.nom, min(et.dateDebutReelle), max(et.dateFinReelle) "
                                + "from EmployeTache et join et.tache t "
                                + "where t.projet.id = :id "
                                + "group by t.id, t.nom "
                                + "order by min(et.dateDebutReelle)", Object[].class)
                .setParameter("id", projet.getId())
                .list());
    }

    /**
     * Affichage :
     * Projet : 4      Nom : Gestion de stock     Date début : 14 Janvier 2013
     * Liste des tâches:
     * Num Nom            Date Début Réelle   Date Fin Réelle
     * 12  Analyse        10/02/2013          20/02/2013
     */
    public void afficherTachesRealisees(Projet projet) {
        afficherEntete(projet);
        System.out.println("Liste des tâches:");
        System.out.printf("%-4s%-15s%-20s%s%n", "Num", "Nom", "Date Début Réelle", "Date Fin Réelle");
        for (Object[] ligne : findTachesRealisees(projet)) {
            System.out.printf("%-4d%-15s%-20s%s%n", (Integer) ligne[0], (String) ligne[1],
                    DateUtil.court((Date) ligne[2]), DateUtil.court((Date) ligne[3]));
        }
    }

    private void afficherEntete(Projet projet) {
        System.out.printf("Projet : %-6d Nom : %-18s Date début : %s%n",
                projet.getId(), projet.getNom(), DateUtil.enLettres(projet.getDateDebut()));
    }
}
