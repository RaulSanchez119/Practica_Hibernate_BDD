package rivera.sanchez.raul.servicios.validaciones;

import org.hibernate.Session;
import org.hibernate.query.Query;
import rivera.sanchez.raul.modelodb.Cliente;
import rivera.sanchez.raul.servicios.HibernateUtil;
import rivera.sanchez.raul.servicios.StaticData;

import java.util.regex.Pattern;

public class ValidarDatosCliente {

    public static boolean existeCliente(int idCliente) {
        Session session = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            String sql = "FROM Cliente WHERE id = :clienteid";
            Query query = session.createQuery(sql);
            query.setParameter("clienteid", idCliente);
            Cliente clienteExistente = (Cliente) query.uniqueResult();
            return clienteExistente != null;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    public static boolean validarIdCliente(int idCliente) {
        boolean esValido = true;

        if(!ValidadorGenerico.validarId(idCliente)) {
                System.out.println("El id del cliente no puede ser negativo.");
                esValido = false;
        } else if (existeCliente(idCliente)) {
            System.out.println("Ya existe un cliente con ese ID. Por favor, elija otro.");
            esValido = false;
        }

        return esValido;
    }

    public static boolean validarIdClienteBajaModificacion(int idCliente, String accion) {
        boolean esValido = true;

        if (!ValidadorGenerico.validarId(idCliente)) {
            System.out.println("El id del cliente no puede ser negativo.");
            esValido = false;
        } else if (!existeCliente(idCliente)) {
            System.out.printf("No existe un cliente con ese ID. No se puede proceder con la %s.\n", accion);
            esValido = false;
        }

        return esValido;
    }

    public static boolean validarCedulaRuc(String cedulaRuc) {
        boolean esValido = true;

        if (cedulaRuc == null || cedulaRuc.trim().length() != 10) {
            System.out.println("La cédula o RUC es inválida. Debe tener 10 caracteres numéricos.");
            esValido = false;
        }

        return esValido;
    }

    public static boolean validarDireccion(String direccion, int maxLength) {
        boolean esValido = true;

        if (direccion == null || direccion.trim().isEmpty() || direccion.length() > maxLength) {
            System.out.println("La dirección es inválida o excede los " + maxLength + " caracteres.");
            esValido = false;
        }

        return esValido;
    }

    public static boolean emailVaildo(String email) {
        boolean esValido = true;

        String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
        Pattern pattern = Pattern.compile(emailRegex);
        if (!pattern.matcher(email).matches()) {
            System.out.println("El correo electrónico es inválido.");
            esValido = false;
        }
        return esValido;
    }
}
