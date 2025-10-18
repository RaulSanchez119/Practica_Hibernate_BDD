package rivera.sanchez.raul.servicios;

import org.hibernate.Session;
import rivera.sanchez.raul.interfaces.ICrudService;
import rivera.sanchez.raul.modelodb.Proveedor;
import rivera.sanchez.raul.servicios.validaciones.ValidadorGenerico;
import rivera.sanchez.raul.servicios.validaciones.ValidarDatosProveedor;
import rivera.sanchez.raul.view.MenuModificaciones;

public class ProveedorService implements ICrudService<Proveedor> {


    @Override
    public void alta() {
        Proveedor proveedor = new Proveedor();

        proveedor.setId(pedirIdProveedor());
        proveedor.setNombreprov(pedirNombre("nombre del proveedor", 50));
        proveedor.setContacto(pedirNombre("nombre del contacto", 50));
        proveedor.setCeluprov(PedirDatosGenericos.pedirNumeroTelefonoOFax("el teléfono móvil del proveedor", 9));
        proveedor.setFijoprov(PedirDatosGenericos.pedirNumeroTelefonoOFax("el fijo del proveedor", 9));

        CRUDService.guardar(proveedor);
    }

    @Override
    public void baja() {
        int id;
        boolean idValida;

        do {
            System.out.print("Introduzca la id del proveedor que deseas eliminar: ");
            id = Entrada.leerEntero();

            idValida = ValidarDatosProveedor.validarIdProveedorBajaModificacion(id);
            if (!idValida) {
                System.out.println("ID inválida. Intente nuevamente.");
            }
        } while (!idValida);

        CRUDService.eliminar(Proveedor.class, id);
    }

    @Override
    public void modificar() {
        int idProveedor;
        boolean idValida;

        do {
            System.out.print("Introduce la ID del proveedor a modificar: ");
            idProveedor = Entrada.leerEntero();

            idValida = ValidarDatosProveedor.validarIdProveedorBajaModificacion(idProveedor);

            if (!idValida) {
                System.out.println("ID inválida. Intente nuevamente.");
            }
        } while (!idValida);

        Session session = null;
        Proveedor proveedor = null;
        try {
            session = CRUDService.getSession();
            proveedor = session.get(Proveedor.class, idProveedor);

            if (proveedor == null) {
                System.out.println("No se encontró el proveedor con el ID proporcionado.");
                return;
            }

            boolean salir = false;
            do {
                MenuModificaciones.mostratMenuModificacionProveedor(proveedor);
                System.out.print("Selecciona una opción: ");
                int opcion = Entrada.leerEntero();

                switch (opcion) {
                    case 1 -> proveedor.setNombreprov(pedirNombre("nombre del proveedor", 50));
                    case 2 -> proveedor.setContacto(pedirNombre("nombre del contacto", 50));
                    case 3 -> proveedor.setCeluprov(PedirDatosGenericos.pedirNumeroTelefonoOFax("teléfono móvil del proveedor", 12));
                    case 4 -> proveedor.setFijoprov(PedirDatosGenericos.pedirNumeroTelefonoOFax("teléfono fijo del proveedor", 12));
                    case 5 -> {
                        CRUDService.actualizar(proveedor, "Proveedor actualizado correctamente.");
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


    //Pedir datos proveedor
    private static int pedirIdProveedor() {
        int idProveedor;
        boolean esValido;
        do{
            System.out.print("Introduce la id del proveedor: ");
            idProveedor = Entrada.leerEntero();
            esValido = ValidarDatosProveedor.validarIdProveedor(idProveedor);
        }while (!esValido);
        return idProveedor;
    }

    private static String pedirNombre(String campo, int maxLength) {
        String nombre;
        boolean esValido;
        do{
            System.out.printf("Introduce el %s (máximo %d caracteres): ", campo, maxLength);
            nombre = Entrada.leerTexto();
            esValido = ValidadorGenerico.validarNombre(nombre, maxLength);
        }while (!esValido);
        return nombre;
    }
}