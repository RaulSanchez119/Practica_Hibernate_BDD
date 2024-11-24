package rivera.sanchez.raul.servicios.validaciones;

import org.hibernate.Session;
import org.hibernate.query.Query;
import rivera.sanchez.raul.modelodb.Producto;
import rivera.sanchez.raul.servicios.HibernateUtil;

public class ValidarDatosProducto {

    public static boolean existeProducto(int idProducto) {
        Session session = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            String sql = "FROM Producto WHERE id = :productoid";
            Query query = session.createQuery(sql);
            query.setParameter("productoid", idProducto);
            Producto productoExistente = (Producto) query.uniqueResult();
            return productoExistente != null;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    public static boolean validarIdProducto(int idProducto) {
        boolean esValido = true;
        if (idProducto < 0) {
            System.out.println("El ID del producto no puede ser negativo.");
            esValido = false;
        } else if (existeProducto(idProducto)) {
            System.out.println("Ya existe un producto con ese ID. Por favor, elija otro.");
            esValido = false;
        }
        return esValido;
    }

    public static boolean validarDescripcion(String descripcion) {
        return descripcion != null && !descripcion.trim().isEmpty() && descripcion.length() <= 50;
    }

    public static boolean validarPrecioUnit(double precioUnit) {
        return precioUnit > 0;
    }

    public static boolean validarExistencia(int existencia) {
        return existencia >= 0;
    }

    public static boolean validarProveedor(int proveedorid) {
        return proveedorid > 0;
    }

    public static boolean validarCategoria(int categoriaid) {
        return categoriaid > 0;
    }

    public static boolean validarIdProductoBajaModificacion(int idProducto) {
        boolean esValido = true;
        if (idProducto < 0) {
            System.out.println("El ID del producto no puede ser negativo.");
            esValido = false;
        }
        return esValido;
    }
}