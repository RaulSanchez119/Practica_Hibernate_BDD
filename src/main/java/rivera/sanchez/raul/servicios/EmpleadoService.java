package rivera.sanchez.raul.servicios;

import org.hibernate.Session;
import rivera.sanchez.raul.interfaces.ICrudService;
import rivera.sanchez.raul.modelodb.Empleado;
import rivera.sanchez.raul.servicios.validaciones.ValidadorGenerico;
import rivera.sanchez.raul.servicios.validaciones.ValidarDatosDetalleOrden;
import rivera.sanchez.raul.servicios.validaciones.ValidarDatosEmpleado;
import rivera.sanchez.raul.servicios.validaciones.ValidarDatosOrden;
import rivera.sanchez.raul.view.MenuModificaciones;

import java.time.LocalDate;



public class EmpleadoService implements ICrudService<Empleado> {

    @Override
    public void alta() {
        Empleado empleado = new Empleado();

        empleado.setId(pedirIdEmpleado());
        empleado.setNombre(pedirNombre("nombre", 30));
        empleado.setApellido(pedirApellido());
        empleado.setFechaNac(pedirFechaNacimiento());
        empleado.setReportaA(pedirEmpleadoReportaA());
        empleado.setExtension(pedirExtension());

        CRUDService.guardar(empleado);
    }

    @Override
    public void baja() {
        int idEmpleado;
        boolean idValida = true;

        do {
            System.out.print("Introduce la ID del empleado a eliminar: ");
            idEmpleado = Entrada.leerEntero();

            idValida = ValidarDatosEmpleado.validarIdEmpleadoBajaModificacion(idEmpleado);

        } while (!idValida);

        CRUDService.eliminar(Empleado.class, idEmpleado);
    }


    @Override
    public void modificar() {
        System.out.print("Introduce la ID del empleado a modificar: ");
        int idEmpleado = Entrada.leerEntero();

        if (!ValidarDatosEmpleado.validarIdEmpleadoBajaModificacion(idEmpleado)) {
            System.out.println("ID inválida. No se puede proceder con la modificación.");
            return;
        }

        Session session = null;
        Empleado empleado;
        try {
            session = CRUDService.getSession();
            empleado = session.get(Empleado.class, idEmpleado);

            if (empleado == null) {
                System.out.println("No se encontró el empleado con el ID proporcionado.");
                return;
            }

            boolean salir = false;
            do {
                MenuModificaciones.mostrarMenuModificarEmpleado(empleado);
                System.out.print("Selecciona una opción: ");
                int opcion = Entrada.leerEntero();

                switch (opcion) {
                    case 1 -> empleado.setNombre(pedirNombre("nombre", 30));
                    case 2 -> empleado.setApellido(pedirApellido());
                    case 3 -> empleado.setFechaNac(pedirFechaNacimiento());
                    case 4 -> empleado.setReportaA(pedirEmpleadoReportaA());
                    case 5 -> {
                        session.beginTransaction();
                        session.update(empleado);
                        session.getTransaction().commit();
                        System.out.println("Cambios guardados correctamente.");
                        salir = true;
                    }
                    case 0 -> {
                        System.out.println("Saliendo sin guardar cambios.");
                        salir = true;
                    }
                    default -> System.out.println("Opción no válida. Intente nuevamente.");
                }
            } while (!salir);

        } catch (Exception e) {
            e.printStackTrace();
            if (session != null && session.getTransaction().isActive()) {
                session.getTransaction().rollback();
            }
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    public static int pedirIdEmpleado() {
        int idEmpleado;
        boolean esValido;
        do {
            System.out.print("Introduce la ID del empleado: ");
            idEmpleado = Entrada.leerEntero();
            esValido = ValidarDatosEmpleado.validarIdEmpleado(idEmpleado);
        } while (!esValido);
        return idEmpleado;
    }

    public static String pedirNombre(String campo, int maxLength) {
        String nombre;
        boolean esValido;
        do {
            System.out.printf("Introduce el %s del empleado (máximo %d caracteres): ", campo, maxLength);
            nombre = Entrada.leerTexto();
            esValido = ValidadorGenerico.validarNombre(nombre, maxLength);
        } while (!esValido);
        return nombre;
    }

    public static String pedirApellido() {
        String apellido;
        boolean esValido;
        do {
            System.out.print("Introduce el apellido del empleado (máximo 30 caracteres): ");
            apellido = Entrada.leerTexto();
            esValido = ValidarDatosEmpleado.validarApellidoEmpleado(apellido, 30);
        } while (!esValido);
        return apellido;
    }

    public static LocalDate pedirFechaNacimiento() {
        LocalDate fechaNacimiento;
        boolean esValido;
        do {
            System.out.print("Introduce la fecha de nacimiento del empleado (YYYY-MM-DD): ");
            fechaNacimiento = Entrada.leerFecha();
            esValido = ValidarDatosEmpleado.validarFechaNacimiento(fechaNacimiento);
        } while (!esValido);
        return fechaNacimiento;
    }

    public static Empleado pedirEmpleadoReportaA() {
        Empleado empleadoReportaA;
        boolean esValido;

        do {
            System.out.print("Introduce la ID del empleado al que reporta (0 para ninguno): ");
            int idReportaA = Entrada.leerEntero();

            if (idReportaA == 0) {
                empleadoReportaA = null;
                esValido = true;
            } else {
                esValido = ValidarDatosEmpleado.validarReportaA(idReportaA);
                if (esValido) {
                    empleadoReportaA = CRUDService.obtener(Empleado.class, idReportaA);

                    if (empleadoReportaA == null) {
                        System.out.println("No se encontró un empleado con esa ID.");
                        esValido = false;
                    }
                } else {
                    empleadoReportaA = null;
                }
            }

        } while (!esValido);

        return empleadoReportaA;
    }

    public static int pedirExtension() {
        int extension;
        boolean esValido;
        do {
            System.out.print("Introduce la extensión del empleado: ");
            extension = Entrada.leerEntero();
            esValido = ValidarDatosEmpleado.validarExtension(extension);
        } while (!esValido);
        return extension;
    }
}