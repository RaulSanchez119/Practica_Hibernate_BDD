package rivera.sanchez.raul.servicios;

import org.hibernate.Session;
import org.hibernate.Transaction;


public class CRUDService {

    public static <T> void guardar(T entidad) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            session.save(entidad);
            transaction.commit();
            System.out.println(Capitalize.capitalize(entidad.getClass().getSimpleName()) + " guardado/a correctamente.");
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    public static <T> void eliminar(Class<T> clase, int id) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            T entidad = session.get(clase, id);
            if (entidad != null) {
                session.delete(entidad);
                transaction.commit();
                System.out.println( entidad.getClass().getSimpleName() + " eliminado/a correctamente.");
            } else {
                System.out.println("Entidad con ID " + id + " no encontrada.");
            }
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    public static <T> T obtener(Class<T> clase, int id) {
        Session session = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            return session.get(clase, id);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }
        return null;
    }
}