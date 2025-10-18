package rivera.sanchez.raul.servicios;

import org.hibernate.Session;
import org.hibernate.Transaction;


public class CRUDService {

    public static Session getSession() {
        return HibernateUtil.getSessionFactory().openSession();
    }

    public static <T> void guardar(T entidad) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = getSession();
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

    public static <T> void eliminar(Class<T> clase, Object id) {
        Session session = getSession();
        Transaction transaction = null;
        try {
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


    public static <T> T obtener(Class<T> clase, Object id) {
        Session session = null;
        try {
            session = getSession();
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

    public static void actualizar(Object entidad, String mensaje) {
        Session session = null;
        Transaction transaction = null;

        try {
            session = getSession();
            transaction = session.beginTransaction();

            session.update(entidad);

            transaction.commit();
            System.out.println(mensaje);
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
}