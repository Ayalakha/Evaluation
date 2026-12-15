package ma.projet.service;

import ma.projet.classes.Categorie;
import ma.projet.classes.Commande;
import ma.projet.classes.LigneCommandeProduit;
import ma.projet.classes.Produit;
import ma.projet.dao.IDao;
import ma.projet.util.DateUtil;

import javax.persistence.TemporalType;
import java.util.Date;
import java.util.List;

public class ProduitService extends AbstractService<Produit> implements IDao<Produit> {

    public ProduitService() {
        super(Produit.class);
    }

    // ---------------------------------------------------------------- Produits par categorie

    public List<Produit> findByCategorie(Categorie categorie) {
        return executerLecture(session -> session.createQuery(
                        "from Produit p where p.categorie.id = :id order by p.reference", Produit.class)
                .setParameter("id", categorie.getId())
                .list());
    }

    public void afficherProduitsParCategorie(Categorie categorie) {
        System.out.println("Categorie : " + categorie.getCode() + " - " + categorie.getLibelle());
        afficherListe(findByCategorie(categorie));
    }

    // ---------------------------------------------------------------- Produits commandes entre deux dates

    public List<Produit> findProduitsCommandesEntreDates(Date debut, Date fin) {
        return executerLecture(session -> session.createQuery(
                        "select distinct l.produit from LigneCommandeProduit l "
                                + "where l.commande.date between :debut and :fin", Produit.class)
                .setParameter("debut", debut, TemporalType.DATE)
                .setParameter("fin", fin, TemporalType.DATE)
                .list());
    }

    public void afficherProduitsCommandesEntreDates(Date debut, Date fin) {
        System.out.println("Produits commandes entre le " + DateUtil.court(debut)
                + " et le " + DateUtil.court(fin) + " :");
        afficherListe(findProduitsCommandesEntreDates(debut, fin));
    }

    // ---------------------------------------------------------------- Produits d'une commande

    public List<LigneCommandeProduit> findLignesParCommande(Commande commande) {
        return executerLecture(session -> session.createQuery(
                        "select l from LigneCommandeProduit l join fetch l.produit "
                                + "where l.commande.id = :id order by l.produit.reference", LigneCommandeProduit.class)
                .setParameter("id", commande.getId())
                .list());
    }

    /**
     * Affichage :
     * Commande : 4     Date : 14 Mars 2013
     * Liste des produits :
     * Référence   Prix    Quantité
     * ES12        120 DH  7
     */
    public void afficherProduitsCommande(Commande commande) {
        System.out.printf("Commande : %-5d Date : %s%n", commande.getId(), DateUtil.enLettres(commande.getDate()));
        System.out.println("Liste des produits :");
        System.out.printf("%-11s %-7s %s%n", "Référence", "Prix", "Quantité");
        for (LigneCommandeProduit l : findLignesParCommande(commande)) {
            System.out.printf("%-11s %-7s %d%n",
                    l.getProduit().getReference(),
                    DateUtil.montant(l.getProduit().getPrix()) + " DH",
                    l.getQuantite());
        }
    }

    // ---------------------------------------------------------------- Prix > 100 DH (requete nommee)

    public List<Produit> findByPrixSuperieur(float prix) {
        return executerLecture(session -> session
                .createNamedQuery("Produit.findByPrixSuperieur", Produit.class)
                .setParameter("prix", prix)
                .list());
    }

    public void afficherProduitsPrixSuperieurA100() {
        System.out.println("Produits dont le prix est superieur a 100 DH :");
        afficherListe(findByPrixSuperieur(100f));
    }

    // ---------------------------------------------------------------- utilitaire

    private void afficherListe(List<Produit> produits) {
        System.out.printf("%-5s %-11s %s%n", "Id", "Référence", "Prix");
        for (Produit p : produits) {
            System.out.printf("%-5d %-11s %s DH%n", p.getId(), p.getReference(), DateUtil.montant(p.getPrix()));
        }
    }
}
