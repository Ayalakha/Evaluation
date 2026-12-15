package ma.projet.test;

import ma.projet.classes.Categorie;
import ma.projet.classes.Commande;
import ma.projet.classes.LigneCommandeProduit;
import ma.projet.classes.Produit;
import ma.projet.service.CategorieService;
import ma.projet.service.CommandeService;
import ma.projet.service.LigneCommandeService;
import ma.projet.service.ProduitService;

import static ma.projet.util.DateUtil.date;

/** Insere un jeu de donnees commun aux programmes de test. */
public class JeuDeDonnees {

    public final Categorie pc, stockage, peripherique;
    public final Produit es12, zr85, ee85, hd50, ms10;
    public final Commande c1, c2, c3, c4;

    public JeuDeDonnees() {
        CategorieService cs = new CategorieService();
        ProduitService ps = new ProduitService();
        CommandeService cmds = new CommandeService();
        LigneCommandeService ls = new LigneCommandeService();

        pc = new Categorie("PC", "Ordinateurs");
        stockage = new Categorie("ST", "Stockage");
        peripherique = new Categorie("PE", "Peripheriques");
        cs.create(pc);
        cs.create(stockage);
        cs.create(peripherique);

        es12 = new Produit("ES12", 120, pc);
        zr85 = new Produit("ZR85", 100, stockage);
        ee85 = new Produit("EE85", 200, pc);
        hd50 = new Produit("HD50", 80, stockage);
        ms10 = new Produit("MS10", 45, peripherique);
        for (Produit p : new Produit[]{es12, zr85, ee85, hd50, ms10}) {
            ps.create(p);
        }

        c1 = new Commande(date("10/01/2013"));
        c2 = new Commande(date("20/02/2013"));
        c3 = new Commande(date("05/03/2013"));
        c4 = new Commande(date("14/03/2013"));
        for (Commande c : new Commande[]{c1, c2, c3, c4}) {
            cmds.create(c);
        }

        ls.create(new LigneCommandeProduit(hd50, c1, 3));
        ls.create(new LigneCommandeProduit(ms10, c1, 10));
        ls.create(new LigneCommandeProduit(es12, c2, 2));
        ls.create(new LigneCommandeProduit(ms10, c3, 4));
        // Commande de l'exemple de l'enonce
        ls.create(new LigneCommandeProduit(es12, c4, 7));
        ls.create(new LigneCommandeProduit(zr85, c4, 14));
        ls.create(new LigneCommandeProduit(ee85, c4, 5));
    }
}
