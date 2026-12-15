package ma.projet.test;

import ma.projet.classes.LigneCommandeProduit;
import ma.projet.service.LigneCommandeService;
import ma.projet.util.HibernateUtil;

public class TestLigneCommandeService {

    public static void main(String[] args) {
        JeuDeDonnees d = new JeuDeDonnees();
        LigneCommandeService service = new LigneCommandeService();

        System.out.println("== findAll ==");
        for (LigneCommandeProduit l : service.findAll()) {
            System.out.println("Commande " + l.getCommande().getId() + " : "
                    + l.getProduit().getReference() + " x " + l.getQuantite());
        }

        System.out.println("== findById(ES12, commande 4) ==");
        LigneCommandeProduit l = service.findById(d.es12.getId(), d.c4.getId());
        System.out.println(l);

        System.out.println("== update (quantite 7 -> 9) ==");
        l.setQuantite(9);
        System.out.println("update : " + service.update(l));
        System.out.println(service.findById(d.es12.getId(), d.c4.getId()));

        System.out.println("== delete ==");
        System.out.println("delete : " + service.delete(l));
        System.out.println("apres suppression : " + service.findById(d.es12.getId(), d.c4.getId()));

        HibernateUtil.shutdown();
    }
}
