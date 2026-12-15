package ma.projet.util;

import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DateUtil {

    private DateUtil() {
    }

    /** Construit une date a partir d'une chaine "dd/MM/yyyy". */
    public static Date date(String jjMmAaaa) {
        try {
            SimpleDateFormat f = new SimpleDateFormat("dd/MM/yyyy");
            f.setLenient(false);
            return f.parse(jjMmAaaa);
        } catch (ParseException e) {
            throw new IllegalArgumentException("Date invalide : " + jjMmAaaa, e);
        }
    }

    /** Formate une date en "dd/MM/yyyy". */
    public static String court(Date d) {
        return d == null ? "" : new SimpleDateFormat("dd/MM/yyyy").format(d);
    }

    /** Formate une date en toutes lettres : "14 Mars 2013". */
    public static String enLettres(Date d) {
        if (d == null) return "";
        String jour = new SimpleDateFormat("dd", Locale.FRENCH).format(d);
        String mois = new SimpleDateFormat("MMMM", Locale.FRENCH).format(d);
        String annee = new SimpleDateFormat("yyyy", Locale.FRENCH).format(d);
        return jour + " " + Character.toUpperCase(mois.charAt(0)) + mois.substring(1) + " " + annee;
    }

    /** Formate un montant sans decimales inutiles : 120 -> "120", 99.5 -> "99,5". */
    public static String montant(double m) {
        return new DecimalFormat("#.##").format(m);
    }
}
