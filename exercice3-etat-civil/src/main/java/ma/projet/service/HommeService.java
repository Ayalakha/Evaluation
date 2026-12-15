package ma.projet.service;

import ma.projet.beans.Femme;
import ma.projet.beans.Homme;
import ma.projet.beans.Mariage;
import ma.projet.dao.IDao;
import ma.projet.util.DateUtil;

import javax.persistence.TemporalType;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import javax.persistence.criteria.Subquery;
import java.util.Date;
import java.util.List;

public class HommeService extends AbstractService<Homme> implements IDao<Homme> {

    public HommeService() {
        super(Homme.class);
    }

    // ---------------------------------------------------------------- Epouses d'un homme entre deux dates

    /** Femmes dont le mariage avec cet homme a commence entre debut et fin. */
    public List<Femme> findEpousesEntreDates(Homme homme, Date debut, Date fin) {
        return executerLecture(session -> session.createQuery(
                        "select m.femme from Mariage m where m.homme.id = :id "
                                + "and m.dateDebut between :debut and :fin order by m.dateDebut", Femme.class)
                .setParameter("id", homme.getId())
                .setParameter("debut", debut, TemporalType.DATE)
                .setParameter("fin", fin, TemporalType.DATE)
                .list());
    }

    public void afficherEpousesEntreDates(Homme homme, Date debut, Date fin) {
        System.out.println("Epouses de " + homme.getNom() + " " + homme.getPrenom()
                + " entre le " + DateUtil.court(debut) + " et le " + DateUtil.court(fin) + " :");
        for (Femme f : findEpousesEntreDates(homme, debut, fin)) {
            System.out.println("  - " + f.getPrenom() + " " + f.getNom()
                    + " (nee le " + DateUtil.court(f.getDateNaissance()) + ")");
        }
    }

    // ---------------------------------------------------------------- Hommes maries a 4 femmes (API Criteria)

    /** Nombre d'hommes ayant epouse 4 femmes differentes entre debut et fin (API Criteria). */
    public long countHommesMariesAQuatreFemmes(Date debut, Date fin) {
        return executerLecture(session -> {
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<Long> cq = cb.createQuery(Long.class);
            Root<Homme> h = cq.from(Homme.class);
            cq.select(cb.count(h)).where(quatreFemmes(cb, cq, h, debut, fin));
            return session.createQuery(cq).getSingleResult();
        });
    }

    /** Liste des hommes ayant epouse 4 femmes differentes entre debut et fin (API Criteria). */
    public List<Homme> findHommesMariesAQuatreFemmes(Date debut, Date fin) {
        return executerLecture(session -> {
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<Homme> cq = cb.createQuery(Homme.class);
            Root<Homme> h = cq.from(Homme.class);
            cq.select(h).where(quatreFemmes(cb, cq, h, debut, fin)).orderBy(cb.asc(h.get("nom")));
            return session.createQuery(cq).getResultList();
        });
    }

    /** Predicat : (nombre de femmes distinctes epousees par h entre debut et fin) = 4. */
    private Predicate quatreFemmes(CriteriaBuilder cb, CriteriaQuery<?> cq, Root<Homme> h, Date debut, Date fin) {
        Subquery<Long> sq = cq.subquery(Long.class);
        Root<Mariage> m = sq.from(Mariage.class);
        sq.select(cb.countDistinct(m.get("femme")))
                .where(cb.equal(m.get("homme"), h),
                        cb.between(m.<Date>get("dateDebut"), debut, fin));
        return cb.equal(sq, 4L);
    }

    public void afficherHommesMariesAQuatreFemmes(Date debut, Date fin) {
        long nb = countHommesMariesAQuatreFemmes(debut, fin);
        System.out.println("Nombre d'hommes maries a quatre femmes entre le " + DateUtil.court(debut)
                + " et le " + DateUtil.court(fin) + " : " + nb);
        for (Homme h : findHommesMariesAQuatreFemmes(debut, fin)) {
            System.out.println("  - " + h.getNom() + " " + h.getPrenom());
        }
    }

    // ---------------------------------------------------------------- Mariages d'un homme avec details

    public List<Mariage> findMariages(Homme homme) {
        return executerLecture(session -> session.createQuery(
                        "select m from Mariage m join fetch m.femme where m.homme.id = :id order by m.dateDebut",
                        Mariage.class)
                .setParameter("id", homme.getId())
                .list());
    }

    /**
     * Affichage :
     * Nom : SAFI SAID
     * Mariages En Cours :
     * 1. Femme : SALIMA RAMI   Date Début : 03/09/1990    Nbr Enfants : 4
     * Mariages échoués :
     * 1. Femme : KARIMA ALAMI  Date Début : 03/09/1989    Date Fin : 03/09/1990    Nbr Enfants : 0
     */
    public void afficherMariages(Homme homme) {
        List<Mariage> mariages = findMariages(homme);
        System.out.println("Nom : " + (homme.getNom() + " " + homme.getPrenom()).toUpperCase());

        System.out.println("Mariages En Cours :");
        int i = 1;
        for (Mariage m : mariages) {
            if (m.isEnCours()) {
                System.out.printf("%d. Femme : %-14s Date Début : %-12s Nbr Enfants : %d%n",
                        i++, nomFemme(m.getFemme()), DateUtil.court(m.getDateDebut()), m.getNbrEnfant());
            }
        }

        System.out.println();
        System.out.println("Mariages échoués :");
        i = 1;
        for (Mariage m : mariages) {
            if (!m.isEnCours()) {
                System.out.printf("%d. Femme : %-14s Date Début : %-12s Date Fin : %-12s Nbr Enfants : %d%n",
                        i++, nomFemme(m.getFemme()), DateUtil.court(m.getDateDebut()),
                        DateUtil.court(m.getDateFin()), m.getNbrEnfant());
            }
        }
    }

    private static String nomFemme(Femme f) {
        return (f.getPrenom() + " " + f.getNom()).toUpperCase();
    }
}
