package ma.projet.service;

import ma.projet.beans.Femme;
import ma.projet.dao.IDao;
import ma.projet.util.DateUtil;

import javax.persistence.TemporalType;
import java.util.Date;
import java.util.List;

public class FemmeService extends AbstractService<Femme> implements IDao<Femme> {

    public FemmeService() {
        super(Femme.class);
    }

    // ---------------------------------------------------------------- Femme la plus agee

    public Femme findLaPlusAgee() {
        return executerLecture(session -> session.createQuery(
                        "from Femme f order by f.dateNaissance asc", Femme.class)
                .setMaxResults(1)
                .uniqueResult());
    }

    // ---------------------------------------------------------------- Requete native nommee

    /** Nombre d'enfants d'une femme pour ses mariages commences entre debut et fin. */
    public int nombreEnfantsEntreDates(Femme femme, Date debut, Date fin) {
        Object resultat = executerLecture(session -> session
                .getNamedNativeQuery("Femme.nbrEnfantsEntreDates")
                .setParameter("idFemme", femme.getId())
                .setParameter("debut", debut, TemporalType.DATE)
                .setParameter("fin", fin, TemporalType.DATE)
                .uniqueResult());
        return resultat == null ? 0 : ((Number) resultat).intValue();
    }

    public void afficherNombreEnfantsEntreDates(Femme femme, Date debut, Date fin) {
        System.out.println("Nombre d'enfants de " + femme.getPrenom() + " " + femme.getNom()
                + " entre le " + DateUtil.court(debut) + " et le " + DateUtil.court(fin)
                + " : " + nombreEnfantsEntreDates(femme, debut, fin));
    }

    // ---------------------------------------------------------------- Requete nommee

    public List<Femme> findMarieesAuMoinsDeuxFois() {
        return executerLecture(session -> session
                .createNamedQuery("Femme.marieesAuMoinsDeuxFois", Femme.class)
                .list());
    }

    public void afficherMarieesAuMoinsDeuxFois() {
        System.out.println("Femmes mariees au moins deux fois :");
        for (Femme f : findMarieesAuMoinsDeuxFois()) {
            System.out.println("  - " + f.getPrenom() + " " + f.getNom());
        }
    }
}
