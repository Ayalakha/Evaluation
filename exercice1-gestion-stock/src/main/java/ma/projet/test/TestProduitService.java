package ma.projet.test;

import ma.projet.classes.Produit;
import ma.projet.service.ProduitService;
import ma.projet.util.HibernateUtil;

import static ma.projet.util.DateUtil.date;

public class TestProduitService {

    public static void main(String[] args) {
        JeuDeDonnees d = new JeuDeDonnees();
        ProduitService service = new ProduitService();

        System.out.println("== CRUD ==");
        service.findAll().forEach(System.out::println);
        Produit p = service.findById(d.hd50.getId());
        p.setPrix(85);
        System.out.println("update HD50 : " + service.update(p) + " -> " + service.findById(p.getId()));

        System.out.println();
        System.out.println("== 1. Produits par categorie ==");
        service.afficherProduitsParCategorie(d.pc);
        System.out.println();
        service.afficherProduitsParCategorie(d.stockage);

        System.out.println();
        System.out.println("== 2. Produits commandes entre deux dates ==");
        service.afficherProduitsCommandesEntreDates(date("01/02/2013"), date("10/03/2013"));

        System.out.println();
        System.out.println("== 3. Produits d'une commande donnee ==");
        service.afficherProduitsCommande(d.c4);

        System.out.println();
        System.out.println("== 4. Produits dont le prix > 100 DH (requete nommee) ==");
        service.afficherProduitsPrixSuperieurA100();

        HibernateUtil.shutdown();
    }
}
