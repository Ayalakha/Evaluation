package ma.projet.service;

import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.io.Serializable;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

/** Implementation commune des operations CRUD de IDao. */
public abstract class AbstractService<T> implements IDao<T> {

    private final Class<T> type;

    protected AbstractService(Class<T> type) {
        this.type = type;
    }

    @Override
    public boolean create(T o) {
        return executerTransaction(session -> session.save(o));
    }

    @Override
    public boolean update(T o) {
        return executerTransaction(session -> session.update(o));
    }

    @Override
    public boolean delete(T o) {
        return executerTransaction(session -> session.delete(o));
    }

    @Override
    public T findById(Serializable id) {
        return executerLecture(session -> session.get(type, id));
    }

    @Override
    public List<T> findAll() {
        return executerLecture(session ->
                session.createQuery("from " + type.getSimpleName(), type).list());
    }

    /** Execute une ecriture dans une transaction ; rollback en cas d'erreur. */
    protected boolean executerTransaction(Consumer<Session> travail) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            travail.accept(session);
            tx.commit();
            return true;
        } catch (RuntimeException e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            System.err.println("Erreur : " + e.getMessage());
            return false;
        }
    }

    /** Execute une lecture dans une session ouverte puis fermee automatiquement. */
    protected <R> R executerLecture(Function<Session, R> travail) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return travail.apply(session);
        }
    }
}
