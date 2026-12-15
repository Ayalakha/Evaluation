package ma.projet.beans;

import javax.persistence.Entity;
import javax.persistence.NamedNativeQuery;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "femme")
// Requete native nommee : nombre d'enfants d'une femme pour les mariages commences entre deux dates
@NamedNativeQuery(name = "Femme.nbrEnfantsEntreDates",
        query = "SELECT COALESCE(SUM(m.nbr_enfant), 0) FROM mariage m "
                + "WHERE m.femme_id = :idFemme AND m.date_debut BETWEEN :debut AND :fin")
// Requete nommee : femmes mariees au moins deux fois
@NamedQuery(name = "Femme.marieesAuMoinsDeuxFois",
        query = "select f from Femme f "
                + "where (select count(m) from Mariage m where m.femme = f) >= 2 "
                + "order by f.nom")
public class Femme extends Personne {

    @OneToMany(mappedBy = "femme")
    private List<Mariage> mariages;

    public Femme() {
    }

    public Femme(String nom, String prenom, String telephone, String adresse, Date dateNaissance) {
        super(nom, prenom, telephone, adresse, dateNaissance);
    }

    public List<Mariage> getMariages() {
        return mariages;
    }

    public void setMariages(List<Mariage> mariages) {
        this.mariages = mariages;
    }
}
