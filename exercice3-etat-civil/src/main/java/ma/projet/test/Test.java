package ma.projet.test;

import ma.projet.beans.Femme;
import ma.projet.beans.Homme;
import ma.projet.beans.Mariage;
import ma.projet.service.FemmeService;
import ma.projet.service.HommeService;
import ma.projet.service.MariageService;
import ma.projet.util.HibernateUtil;

import static ma.projet.util.DateUtil.court;
import static ma.projet.util.DateUtil.date;

public class Test {

    public static void main(String[] args) {
        HommeService hs = new HommeService();
        FemmeService fs = new FemmeService();
        MariageService ms = new MariageService();

        // ------------------------------------------------ 1. Creer 10 femmes et 5 hommes
        Femme salima = new Femme("RAMI", "Salima", "0661000001", "Rabat", date("12/05/1968"));
        Femme amal = new Femme("ALI", "Amal", "0661000002", "Sale", date("23/01/1972"));
        Femme wafa = new Femme("ALAOUI", "Wafa", "0661000003", "Temara", date("08/07/1975"));
        Femme karima = new Femme("ALAMI", "Karima", "0661000004", "Rabat", date("30/11/1966"));
        Femme nadia = new Femme("BERRADA", "Nadia", "0661000005", "Kenitra", date("14/02/1963"));
        Femme laila = new Femme("CHRAIBI", "Laila", "0661000006", "Rabat", date("02/09/1970"));
        Femme sara = new Femme("FASSI", "Sara", "0661000007", "Sale", date("19/04/1974"));
        Femme hind = new Femme("OUAZZANI", "Hind", "0661000008", "Rabat", date("25/12/1978"));
        Femme meryem = new Femme("SQALLI", "Meryem", "0661000009", "Temara", date("06/06/1980"));
        Femme fatima = new Femme("ZIANI", "Fatima", "0661000010", "Kenitra", date("17/03/1958"));
        Femme[] femmes = {salima, amal, wafa, karima, nadia, laila, sara, hind, meryem, fatima};
        for (Femme f : femmes) {
            fs.create(f);
        }

        Homme said = new Homme("SAFI", "Said", "0662000001", "Rabat", date("10/10/1962"));
        Homme karim = new Homme("ALAOUI", "Karim", "0662000002", "Sale", date("05/05/1964"));
        Homme omar = new Homme("BENNANI", "Omar", "0662000003", "Rabat", date("21/08/1960"));
        Homme youssef = new Homme("IDRISSI", "Youssef", "0662000004", "Kenitra", date("13/03/1955"));
        Homme hamza = new Homme("TAZI", "Hamza", "0662000005", "Temara", date("29/09/1978"));
        for (Homme h : new Homme[]{said, karim, omar, youssef, hamza}) {
            hs.create(h);
        }

        // Mariages (dateFin = null -> mariage en cours)
        ms.create(new Mariage(said, karima, date("03/09/1989"), date("03/09/1990"), 0));
        ms.create(new Mariage(said, salima, date("03/09/1990"), null, 4));
        ms.create(new Mariage(said, amal, date("03/09/1995"), null, 2));
        ms.create(new Mariage(said, wafa, date("04/11/2000"), null, 3));
        ms.create(new Mariage(karim, karima, date("01/01/1992"), null, 2));
        ms.create(new Mariage(omar, nadia, date("10/05/1985"), date("10/05/1995"), 1));
        ms.create(new Mariage(omar, laila, date("20/03/1996"), null, 3));
        ms.create(new Mariage(omar, sara, date("12/12/1998"), null, 1));
        ms.create(new Mariage(omar, hind, date("05/07/2001"), null, 0));
        ms.create(new Mariage(youssef, fatima, date("01/01/1980"), date("01/01/1990"), 5));
        ms.create(new Mariage(youssef, nadia, date("15/06/1997"), null, 2));
        ms.create(new Mariage(hamza, meryem, date("01/02/2005"), null, 1));

        // ------------------------------------------------ 2. Liste des femmes
        titre("Liste des femmes");
        System.out.printf("%-4s %-10s %-10s %-10s %s%n", "Id", "Nom", "Prenom", "Ville", "Naissance");
        for (Femme f : fs.findAll()) {
            System.out.printf("%-4d %-10s %-10s %-10s %s%n",
                    f.getId(), f.getNom(), f.getPrenom(), f.getAdresse(), court(f.getDateNaissance()));
        }

        // ------------------------------------------------ 3. Femme la plus agee
        titre("Femme la plus agee");
        Femme agee = fs.findLaPlusAgee();
        System.out.println(agee.getPrenom() + " " + agee.getNom() + ", nee le " + court(agee.getDateNaissance()));

        // ------------------------------------------------ 4. Epouses d'un homme donne
        titre("Epouses d'un homme entre deux dates");
        hs.afficherEpousesEntreDates(said, date("01/01/1989"), date("31/12/1996"));

        // ------------------------------------------------ 5. Nombre d'enfants d'une femme entre deux dates
        titre("Nombre d'enfants d'une femme entre deux dates (requete native nommee)");
        fs.afficherNombreEnfantsEntreDates(nadia, date("01/01/1980"), date("31/12/2000"));

        // ------------------------------------------------ 6. Femmes mariees deux fois ou plus
        titre("Femmes mariees deux fois ou plus (requete nommee)");
        fs.afficherMarieesAuMoinsDeuxFois();

        // ------------------------------------------------ 7. Hommes maries a quatre femmes
        titre("Hommes maries a quatre femmes entre deux dates (API Criteria)");
        hs.afficherHommesMariesAQuatreFemmes(date("01/01/1985"), date("31/12/2005"));

        // ------------------------------------------------ 8. Mariages d'un homme avec details
        titre("Mariages d'un homme avec tous les details");
        hs.afficherMariages(said);

        HibernateUtil.shutdown();
    }

    private static void titre(String t) {
        System.out.println();
        System.out.println("==== " + t + " ====");
    }
}
