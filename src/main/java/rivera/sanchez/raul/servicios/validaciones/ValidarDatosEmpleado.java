package rivera.sanchez.raul.servicios.validaciones;

import org.hibernate.Session;
import org.hibernate.query.Query;
import rivera.sanchez.raul.modelodb.Empleado;
import rivera.sanchez.raul.servicios.HibernateUtil;
import java.time.LocalDate;

public class ValidarDatosEmpleado {

    public static boolean esOpcionValida(int opcionElegida, int opcionMaxima) {
        return opcionElegida >= 0 && opcionElegida <= opcionMaxima;
    }

    public static boolean existeEmpleado(int idEmpleado) {
        Session session = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            String sql = "FROM Empleado WHERE id = :empleadoid";
            Query query = session.createQuery(sql);
            query.setParameter("empleadoid", idEmpleado);
            Empleado empleadoExistente = (Empleado) query.uniqueResult();
            return empleadoExistente != null;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    public static boolean validarIdEmpleado(int idEmpleado) {
        boolean esValido = true;

        if (idEmpleado < 0) {
            System.out.println("El ID del empleado no puede ser negativo.");
            esValido = false;
        } else if (ValidarDatosEmpleado.existeEmpleado(idEmpleado)) {
            System.out.println("Ya existe un empleado con ese ID. Por favor, elija otro.");
            esValido = false;
        }

        return esValido;
    }

    public static boolean validarIdEmpleadoBajaModificacion(int idEmpleado) {
        boolean esValido = true;

        if (idEmpleado < 0) {
            System.out.println("El ID del empleado no puede ser negativo.");
            esValido = false;
        } else if (!ValidarDatosEmpleado.existeEmpleado(idEmpleado)) {
            System.out.println("No existe un empleado con ese ID. No se puede proceder con la eliminación o modificación.");
            esValido = false;
        }

        return esValido;
    }

    public static boolean validarNombreEmpleado(String nombre, int maxLength) {
        boolean esValido = true;

        if (nombre == null || nombre.trim().isEmpty() || nombre.length() > maxLength) {
            System.out.println("El nombre del empleado es inválido o excede los " + maxLength + " caracteres.");
            esValido = false;
        }

        return esValido;
    }

    public static boolean validarApellidoEmpleado(String apellido, int maxLength) {
        boolean esValido = true;

        if (apellido == null || apellido.trim().isEmpty() || apellido.length() > maxLength) {
            System.out.println("El apellido del empleado es inválido o excede los " + maxLength + " caracteres.");
            esValido = false;
        }

        return esValido;
    }

    public static boolean validarFechaNacimiento(LocalDate fechaNacimiento) {
        boolean esValido = true;

        if (fechaNacimiento == null || fechaNacimiento.isAfter(LocalDate.now())) {
            System.out.println("La fecha de nacimiento no puede ser futura.");
            esValido = false;
        }

        return esValido;
    }

    public static boolean validarReportaA(int idEmpleadoReportaA) {
        boolean esValido = true;

        if (idEmpleadoReportaA <= 0 || !ValidarDatosEmpleado.existeEmpleado(idEmpleadoReportaA)) {
            System.out.println("El ID de la persona a quien reporta el empleado es inválido o no existe.");
            esValido = false;
        }

        return esValido;
    }

    public static boolean validarExtension(Integer extension) {
        boolean esValido = true;

        if (extension == null || extension <= 0 || extension > 99999) {
            System.out.println("La extensión debe ser un número válido entre 1 y 99999.");
            esValido = false;
        }

        return esValido;
    }

    public static boolean validarTelefonoMovil(String movil) {
        boolean esValido = true;

        if (movil != null && movil.length() > 12) {
            System.out.println("El teléfono móvil no puede exceder los 12 caracteres.");
            esValido = false;
        }

        return esValido;
    }
}