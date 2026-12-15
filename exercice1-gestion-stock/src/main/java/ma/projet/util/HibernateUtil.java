package ma.projet.util;

import ma.projet.classes.Categorie;
import ma.projet.classes.Commande;
import ma.projet.classes.LigneCommandeProduit;
import ma.projet.classes.Produit;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.io.InputStream;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

public class HibernateUtil {

    // Reference forte pour que le niveau de log ne soit pas perdu
    private static final Logger HIBERNATE_LOGGER = Logger.getLogger("org.hibernate");

    private static final SessionFactory SESSION_FACTORY = buildSessionFactory();

    private HibernateUtil() {
    }

    private static SessionFactory buildSessionFactory() {
        HIBERNATE_LOGGER.setLevel(Level.WARNING);
        try {
            Properties props = new Properties();
            try (InputStream in = HibernateUtil.class.getClassLoader()
                    .getResourceAsStream("application.properties")) {
                if (in == null) {
                    throw new IllegalStateException("Fichier application.properties introuvable");
                }
                props.load(in);
            }
            // Les proprietes systeme -Dhibernate.xxx=... surchargent le fichier
            for (String key : System.getProperties().stringPropertyNames()) {
                if (key.startsWith("hibernate.")) {
                    props.setProperty(key, System.getProperty(key));
                }
            }

            return new Configuration()
                    .addProperties(props)
                    .addAnnotatedClass(Categorie.class)
                    .addAnnotatedClass(Produit.class)
                    .addAnnotatedClass(Commande.class)
                    .addAnnotatedClass(LigneCommandeProduit.class)
                    .buildSessionFactory();
        } catch (Exception e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static SessionFactory getSessionFactory() {
        return SESSION_FACTORY;
    }

    public static void shutdown() {
        SESSION_FACTORY.close();
    }
}
