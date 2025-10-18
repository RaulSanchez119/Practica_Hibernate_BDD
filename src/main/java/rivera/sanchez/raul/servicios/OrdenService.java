package rivera.sanchez.raul.servicios;

import org.hibernate.Session;
import rivera.sanchez.raul.interfaces.ICrudService;
import rivera.sanchez.raul.modelodb.Cliente;
import rivera.sanchez.raul.modelodb.Empleado;
import rivera.sanchez.raul.modelodb.Orden;
import rivera.sanchez.raul.servicios.validaciones.ValidarDatosOrden;
import rivera.sanchez.raul.view.MenuModificaciones;

import java.time.LocalDate;

public class OrdenService implements ICrudService<Orden> {


    @Override
    public void alta() {
        Orden orden = new Orden();

        orden.setId(pedirIdOrden());
        orden.setEmpleadoid(pedirIdEmpleadoAsociado());
        orden.setClienteid(pedirIdClienteAsociado());
        orden.setFechaorden(LocalDate.now());
        orden.setDescuento(pedirDescuento());

        CRUDService.guardar(orden);
    }

    @Override
    public void baja() {
        int idOrden;
        boolean idValida;

        do {
            System.out.print("Introduce la ID de la orden a eliminar: ");
            idOrden = Entrada.leerEntero();

            idValida = ValidarDatosOrden.validarIdOrdenBajaModificacion(idOrden);

            if (!idValida) {
                System.out.println("Inténtelo de nuevo.");
            }

        } while (!idValida);

        CRUDService.eliminar(Orden.class, idOrden);
    }

    @Override
    public void modificar() {
        int idOrden;
        boolean idValida = true;

        do {
            System.out.print("Introduce la ID de la orden a modificar: ");
            idOrden = Entrada.leerEntero();
            idValida = ValidarDatosOrden.validarIdOrdenBajaModificacion(idOrden);
        } while (!idValida);


        Session session = null;
        Orden orden;
        try {
            session = CRUDService.getSession();
            orden = session.get(Orden.class, idOrden);

            if (orden == null) {
                System.out.println("No se encontró la orden con el ID proporcionado.");
                return;
            }

            boolean salir = false;
            do {
                MenuModificaciones.mostrarMenuModificarOrden(orden);
                System.out.print("Selecciona una opción: ");
                int opcion = Entrada.leerEntero();

                switch (opcion) {
                    case 1 -> orden.setEmpleadoid(pedirIdEmpleadoAsociado());
                    case 2 -> orden.setClienteid(pedirIdClienteAsociado());
                    case 3 -> orden.setDescuento(pedirDescuento());
                    case 4 -> {
                        session.beginTransaction();
                        session.update(orden);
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

    // Pedir datos orden
    private static int pedirIdOrden() {
        int idOrden;
        boolean esValido;
        do {
            System.out.print("Introduce la ID de la orden: ");
            idOrden = Entrada.leerEntero();
            esValido = ValidarDatosOrden.validarIdOrden(idOrden);
        } while (!esValido);
        return idOrden;
    }

    private static Empleado pedirIdEmpleadoAsociado() {
        Empleado empleadoAsociado;
        boolean esValido;
        do {
            System.out.print("Introduce la ID del empleado al que reporta: ");
            int idEmpleadoAsociado = Entrada.leerEntero();

            esValido = ValidarDatosOrden.validarIDEmpleadoAsociado(idEmpleadoAsociado);

            if (esValido) {
                empleadoAsociado = CRUDService.obtener(Empleado.class, idEmpleadoAsociado);

                if (empleadoAsociado == null) {
                    System.out.println("No se encontró un empleado con esa ID.");
                }
            } else {
                empleadoAsociado = null;
            }

        } while (!esValido || empleadoAsociado == null);

        return empleadoAsociado;
    }

    private static Cliente pedirIdClienteAsociado() {
        Cliente clienteAsociado;
        boolean esValido;
        do {
            System.out.print("Introduce la ID del cliente asociado a la orden: ");
            int idClienteAsociado = Entrada.leerEntero();

            esValido = ValidarDatosOrden.validarIdClienteAsociado(idClienteAsociado);

            if (esValido) {
                clienteAsociado = CRUDService.obtener(Cliente.class, idClienteAsociado);

                if (clienteAsociado == null) {
                    System.out.println("No se encontró un cliente con esa ID.");
                }
            } else {
                clienteAsociado = null;
            }

        } while (!esValido || clienteAsociado == null);

        return clienteAsociado;
    }


    private Integer pedirDescuento() {
        Integer descuentoOrden;
        boolean esValido;

        do{
            System.out.print("Introduce la descuento de la orden (Si no tiene descuento pule 0): ");
            descuentoOrden = Entrada.leerEntero();
            if(descuentoOrden == 0) {
                esValido = true;
                descuentoOrden = null;
            } else {
                esValido = ValidarDatosOrden.validarDescuenteo(descuentoOrden);
            }
        }while(!esValido);
    return descuentoOrden;
    }
}