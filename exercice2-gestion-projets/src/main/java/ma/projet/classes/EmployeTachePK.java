package ma.projet.classes;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

/** Cle composee de EmployeTache : (employe, tache). */
@Embeddable
public class EmployeTachePK implements Serializable {

    private static final long serialVersionUID = 1L;

    @Column(name = "employe_id")
    private int employe;

    @Column(name = "tache_id")
    private int tache;

    public EmployeTachePK() {
    }

    public EmployeTachePK(int employe, int tache) {
        this.employe = employe;
        this.tache = tache;
    }

    public int getEmploye() {
        return employe;
    }

    public void setEmploye(int employe) {
        this.employe = employe;
    }

    public int getTache() {
        return tache;
    }

    public void setTache(int tache) {
        this.tache = tache;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof EmployeTachePK)) return false;
        EmployeTachePK that = (EmployeTachePK) o;
        return employe == that.employe && tache == that.tache;
    }

    @Override
    public int hashCode() {
        return Objects.hash(employe, tache);
    }
}
