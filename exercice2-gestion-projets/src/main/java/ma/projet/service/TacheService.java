package ma.projet.service;

import ma.projet.classes.Tache;
import ma.projet.dao.IDao;
import ma.projet.util.DateUtil;

import javax.persistence.TemporalType;
import java.util.Date;
import java.util.List;

public class TacheService extends AbstractService<Tache> implements IDao<Tache> {

    public TacheService() {
        super(Tache.class);
    }

    // ---------------------------------------------------------------- Prix > 1000 DH (requete nommee)

    public List<Tache> findByPrixSuperieur(double prix) {
        return executerLecture(session -> session
                .createNamedQuery("Tache.findByPrixSuperieur", Tache.class)
                .setParameter("prix", prix)
                .list());
    }

    public void afficherTachesPrixSuperieurA1000() {
        System.out.println("Taches dont le prix est superieur a 1000 DH :");
        afficherListe(findByPrixSuperieur(1000));
    }

    // ---------------------------------------------------------------- Taches realisees entre deux dates

    /** Taches dont la realisation (dates reelles) se situe entierement entre debut et fin. */
    public List<Tache> findTachesRealiseesEntreDates(Date debut, Date fin) {
        return executerLecture(session -> session.createQuery(
                        "select distinct et.tache from EmployeTache et "
                                + "where et.dateDebutReelle >= :debut and et.dateFinReelle <= :fin", Tache.class)
                .setParameter("debut", debut, TemporalType.DATE)
                .setParameter("fin", fin, TemporalType.DATE)
                .list());
    }

    public void afficherTachesRealiseesEntreDates(Date debut, Date fin) {
        System.out.println("Taches realisees entre le " + DateUtil.court(debut)
                + " et le " + DateUtil.court(fin) + " :");
        afficherListe(findTachesRealiseesEntreDates(debut, fin));
    }

    private void afficherListe(List<Tache> taches) {
        System.out.printf("%-5s %-15s %-20s %s%n", "Num", "Nom", "Projet", "Prix");
        for (Tache t : taches) {
            System.out.printf("%-5d %-15s %-20s %s DH%n",
                    t.getId(), t.getNom(), t.getProjet().getNom(), DateUtil.montant(t.getPrix()));
        }
    }
}
