package rivera.sanchez.raul.servicios.validaciones;

import org.hibernate.Session;
import org.hibernate.query.Query;
import rivera.sanchez.raul.modelodb.Categoria;
import rivera.sanchez.raul.servicios.CRUDService;
import rivera.sanchez.raul.servicios.HibernateUtil;

public class ValidarDatosCategoria {

    public static boolean existeCategoria(int categoriaId) {
        Session session = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            String sql = "FROM Categoria WHERE id = :categoriaId";
            Query query = session.createQuery(sql);
            query.setParameter("categoriaId", categoriaId);
            Categoria categoriaExistente = (Categoria) query.uniqueResult();
            return categoriaExistente != null;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    public static boolean validarIdCategoria(int categoriaId) {
        boolean esValido = true;

        if (categoriaId < 0) {
            System.out.println("El ID de la categoría no puede ser negativo.");
            esValido = false;
        } else if (existeCategoria(categoriaId)) {
            System.out.println("Ya existe una categoría con ese ID. Por favor, elija otro.");
            esValido = false;
        }

        return esValido;
    }

    public static boolean validarIdCategoriaBajaModificacion(int categoriaId) {
        boolean idValida = true;

        if (!ValidadorGenerico.validarId(categoriaId)) {
            idValida = false;
        } else {
            Categoria categoria = CRUDService.obtener(Categoria.class, categoriaId);
            if (categoria == null) {
                System.out.println("No existe una categoría con esa ID.");
                idValida = false;
            }
        }
        return idValida;
    }

}