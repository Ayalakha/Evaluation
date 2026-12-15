package ma.projet.classes;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

/** Cle composee de la ligne de commande : (produit, commande). */
@Embeddable
public class LigneCommandePK implements Serializable {

    private static final long serialVersionUID = 1L;

    @Column(name = "produit_id")
    private int produit;

    @Column(name = "commande_id")
    private int commande;

    public LigneCommandePK() {
    }

    public LigneCommandePK(int produit, int commande) {
        this.produit = produit;
        this.commande = commande;
    }

    public int getProduit() {
        return produit;
    }

    public void setProduit(int produit) {
        this.produit = produit;
    }

    public int getCommande() {
        return commande;
    }

    public void setCommande(int commande) {
        this.commande = commande;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof LigneCommandePK)) return false;
        LigneCommandePK that = (LigneCommandePK) o;
        return produit == that.produit && commande == that.commande;
    }

    @Override
    public int hashCode() {
        return Objects.hash(produit, commande);
    }
}
