package rivera.sanchez.raul.controlador;

import rivera.sanchez.raul.interfaces.ICrudService;
import rivera.sanchez.raul.modelodb.*;
import rivera.sanchez.raul.servicios.*;
import rivera.sanchez.raul.servicios.validaciones.ValidadorGenerico;
import rivera.sanchez.raul.view.MenuView;

public class MenuController {

    private static ICrudService<Empleado> empleadoService = new EmpleadoService();
    private static ICrudService<Proveedor> proveedorService = new ProveedorService();
    private static ICrudService<Categoria> categoriaService = new CategoriaService();
    private static ICrudService<Cliente> clienteService = new ClienteService();
    private static ICrudService<Orden> ordenService = new OrdenService();
    private static ICrudService<Producto> productoService = new ProductoService();
    private static ICrudService<DetalleOrden> detalleOrdenService = new DetalleOrdenService();

    public static int pideOpcionMenu(int opcionMaxima) {
        int opcionElegida = -1;
        boolean esValido;

        do {
            System.out.print("Introduzca una opción válida del menú: ");
            opcionElegida = Entrada.leerEntero();
            esValido = ValidadorGenerico.esOpcionValida(opcionElegida, opcionMaxima);
            if (!esValido) {
                System.out.println("¡Error! -> La opción introducida no es válida");
            }
        } while (!esValido);
        return opcionElegida;
    }

    public static void gestionarOpcionMenuPrincipal(int opcion) {
        switch (opcion) {
            case 0 -> System.out.println("Programa finalizado");
            case 1 -> gestionarAltas();
            case 2 -> gestionarModificaciones();
            case 3 -> gestionarBajas();
            default -> System.out.println("Opción inválida, intenta de nuevo.");
        }
    }

    private static void gestionarAltas() {
        int opcionAltas;
        do {
            MenuView.mostrarMenuAltas();
            opcionAltas = pideOpcionMenu(StaticData.ALTAS_DETALLE_ORDENES);

            switch (opcionAltas) {
                case 1 -> empleadoService.alta();
                case 2 -> proveedorService.alta();
                case 3 -> categoriaService.alta();
                case 4 -> clienteService.alta();
                case 5 -> ordenService.alta();
                case 6 -> productoService.alta();
                case 7 -> detalleOrdenService.alta();
                case 0 -> System.out.println("Volviendo al menú principal.");
                default -> System.out.println("Opción inválida, intenta de nuevo.");
            }
        } while (opcionAltas != StaticData.OPCION_SALIDA_MENU);
    }

    private static void gestionarBajas() {
        int opcionBajas;
        do {
            MenuView.mostrarMenuBajas();
            opcionBajas = pideOpcionMenu(StaticData.BAJAS_DETALLE_ORDENES);

            switch (opcionBajas) {
                case 1 -> empleadoService.baja();
                case 2 -> proveedorService.baja();
                case 3 -> categoriaService.baja();
                case 4 -> clienteService.baja();
                case 5 -> ordenService.baja();
                case 6 -> productoService.baja();
                case 7 -> detalleOrdenService.baja();
                case 0 -> System.out.println("Volviendo al menú principal.");
                default -> System.out.println("Opción inválida, intenta de nuevo.");
            }
        } while (opcionBajas != StaticData.OPCION_SALIDA_MENU);
    }

    private static void gestionarModificaciones() {
        int opcionModificaciones;
        do {
            MenuView.mostrarMenuModificacion();
            opcionModificaciones = pideOpcionMenu(StaticData.MODIFICAR_DETALLE_ORDENES);

            switch (opcionModificaciones) {
                case 1 -> empleadoService.modificar();
                case 2 -> proveedorService.modificar();
                case 3 -> categoriaService.modificar();
                case 4 -> clienteService.modificar();
                case 5 -> ordenService.modificar();
                case 6 -> productoService.modificar();
                case 7 -> detalleOrdenService.modificar();
                case 0 -> System.out.println("Volviendo al menú principal.");
                default -> System.out.println("Opción inválida, intenta de nuevo.");
            }
        } while (opcionModificaciones != StaticData.OPCION_SALIDA_MENU);
    }
}