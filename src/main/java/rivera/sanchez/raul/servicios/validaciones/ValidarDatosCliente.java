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

        if (idCliente < 0) {
            System.out.println("El id del cliente no puede ser negativo.");
            esValido = false;
        } else if (ValidarDatosCliente.existeCliente(idCliente)) {
            System.out.println("Ya existe un cliente con ese ID. Por favor, elija otro.");
            esValido = false;
        }

        return esValido;
    }

    public static boolean validarIdClienteBajaModificacion(int idCliente) {
        boolean esValido = true;

        if (idCliente < 0) {
            System.out.println("El id del cliente no puede ser negativo.");
            esValido = false;
        } else if (!ValidarDatosCliente.existeCliente(idCliente)) {
            System.out.println("No existe un cliente con ese ID. No se puede proceder con la eliminación.");
            esValido = false;
        }

        return esValido;
    }

    public static boolean validarCedulaRuc(String cedulaRuc) {
        boolean esValido = true;

        if (cedulaRuc == null || cedulaRuc.trim().length() != 10) {
            System.out.println("La cédula o RUC es inválida. Debe tener 10 caracteres.");
            esValido = false;
        }

        return esValido;
    }

    public static boolean validarNombre(String nombre, int maxLength) {
        boolean esValido = true;

        if (nombre == null || nombre.trim().isEmpty() || nombre.length() > maxLength) {
            System.out.println("El nombre es inválido o excede los " + maxLength + " caracteres.");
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

    public static boolean validarFax(String fax) {
        boolean esValido = true;

        if (fax != null && fax.length() > 12) {
            System.out.println("El fax no puede exceder los 12 caracteres.");
            esValido = false;
        }

        return esValido;
    }

    public static boolean validarTelefonoMovil(String celular) {
        boolean esValido = true;

        if (celular != null && celular.length() > 12) {
            System.out.println("El teléfono móvil no puede exceder los 12 caracteres.");
            esValido = false;
        }

        return esValido;
    }

    public static boolean validarFijo(String fijo) {
        boolean esValido = true;

        if (fijo != null && fijo.length() > 12) {
            System.out.println("El teléfono fijo no puede exceder los 12 caracteres.");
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
