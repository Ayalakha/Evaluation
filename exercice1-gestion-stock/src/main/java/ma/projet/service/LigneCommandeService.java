package ma.projet.service;

import ma.projet.classes.LigneCommandePK;
import ma.projet.classes.LigneCommandeProduit;
import ma.projet.dao.IDao;

import java.util.List;

public class LigneCommandeService extends AbstractService<LigneCommandeProduit>
        implements IDao<LigneCommandeProduit> {

    public LigneCommandeService() {
        super(LigneCommandeProduit.class);
    }

    /** Recherche par cle composee (produit, commande). */
    public LigneCommandeProduit findById(int idProduit, int idCommande) {
        return findById(new LigneCommandePK(idProduit, idCommande));
    }

    /** findAll avec chargement du produit et de la commande (utilisables hors session). */
    @Override
    public List<LigneCommandeProduit> findAll() {
        return executerLecture(session -> session.createQuery(
                "select l from LigneCommandeProduit l join fetch l.produit join fetch l.commande",
                LigneCommandeProduit.class).list());
    }
}
