package ma.projet.service;

import ma.projet.classes.EmployeTache;
import ma.projet.classes.EmployeTachePK;
import ma.projet.dao.IDao;

import java.util.List;

public class EmployeTacheService extends AbstractService<EmployeTache> implements IDao<EmployeTache> {

    public EmployeTacheService() {
        super(EmployeTache.class);
    }

    /** Recherche par cle composee (employe, tache). */
    public EmployeTache findById(int idEmploye, int idTache) {
        return findById(new EmployeTachePK(idEmploye, idTache));
    }

    /** findAll avec chargement de l'employe et de la tache (utilisables hors session). */
    @Override
    public List<EmployeTache> findAll() {
        return executerLecture(session -> session.createQuery(
                "select et from EmployeTache et join fetch et.employe join fetch et.tache",
                EmployeTache.class).list());
    }
}
