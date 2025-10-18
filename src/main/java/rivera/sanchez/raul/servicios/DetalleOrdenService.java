package rivera.sanchez.raul.servicios;


import org.hibernate.Session;
import rivera.sanchez.raul.interfaces.ICrudService;
import rivera.sanchez.raul.modelodb.DetalleOrden;
import rivera.sanchez.raul.modelodb.DetalleOrdenId;
import rivera.sanchez.raul.modelodb.Orden;
import rivera.sanchez.raul.modelodb.Producto;
import rivera.sanchez.raul.servicios.validaciones.ValidarDatosDetalleOrden;
import rivera.sanchez.raul.servicios.validaciones.ValidarDatosOrden;
import rivera.sanchez.raul.view.MenuModificaciones;


public class DetalleOrdenService implements ICrudService<DetalleOrden> {

    @Override
    public void alta() {

        DetalleOrden detalleOrden = new DetalleOrden();
        DetalleOrdenId detalleOrdenId = new DetalleOrdenId();

        Integer ordenId = pedirOrdenId();
        Integer detalleId = pedirDetalleId();

        detalleOrdenId.setOrdenid(ordenId);
        detalleOrdenId.setDetalleid(detalleId);

        detalleOrden.setId(detalleOrdenId);

        boolean esUnico = CRUDService.obtener(DetalleOrden.class, detalleOrdenId) == null;
        if (!esUnico) {
            System.out.println("Ya existe un detalle con esta combinación de OrdenID y DetalleID. Intentelo de nuevo.");
            return;
        }

        Orden orden = CRUDService.obtener(Orden.class, ordenId);
        if (orden == null) {
            System.out.println("No se encontró la orden con ID: " + ordenId);
            return;
        }

        detalleOrden.setOrdenid(orden);

        Producto producto = pedirIdProducto();
        Integer cantidad = pedirCantidad();

        detalleOrden.setProductoid(producto);
        detalleOrden.setCantidad(cantidad);

        CRUDService.guardar(detalleOrden);
    }


    @Override
    public void baja() {
        int ordenId;
        int detalleId;
        boolean esValido;

        do {
            System.out.print("Introduce la ID de la orden a eliminar: ");
            ordenId = Entrada.leerEntero();
            esValido = ValidarDatosOrden.existeOrden(ordenId);
            if (!esValido) {
                System.out.println("La ID de la orden no existe.");
            }
        } while (!esValido);

        do {
            System.out.print("Introduce la ID del detalle de la orden a eliminar: ");
            detalleId = Entrada.leerEntero();
            esValido = ValidarDatosDetalleOrden.existeDetalleOrden(ordenId, detalleId);
            if (!esValido) {
                System.out.println("El detalle de la orden con ese ID no existe.");
            }
        } while (!esValido);

        DetalleOrdenId detalleOrdenId = new DetalleOrdenId();
        detalleOrdenId.setOrdenid(ordenId);
        detalleOrdenId.setDetalleid(detalleId);

        CRUDService.eliminar(DetalleOrden.class, detalleOrdenId);
    }

    @Override
    public void modificar() {
        int ordenId;
        int detalleId;
        boolean esValido;

        do {
            System.out.print("Introduce la ID de la orden a modificar: ");
            ordenId = Entrada.leerEntero();
            esValido = ValidarDatosOrden.existeOrden(ordenId);
            if (!esValido) {
                System.out.println("La ID de la orden no existe.");
            }
        } while (!esValido);

        do {
            System.out.print("Introduce la ID del detalle de la orden a modificar: ");
            detalleId = Entrada.leerEntero();
            esValido = ValidarDatosDetalleOrden.existeDetalleOrden(ordenId, detalleId);
            if (!esValido) {
                System.out.println("El detalle de la orden con ese ID no existe.");
            }
        } while (!esValido);

        DetalleOrdenId detalleOrdenId = new DetalleOrdenId();
        detalleOrdenId.setOrdenid(ordenId);
        detalleOrdenId.setDetalleid(detalleId);

        Session session = null;
        DetalleOrden detalleOrden = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            detalleOrden = session.get(DetalleOrden.class, detalleOrdenId);

            if (detalleOrden == null) {
                System.out.println("No se encontró el detalle de orden con los IDs proporcionados.");
                return;
            }

            boolean salir = false;
            do {
                MenuModificaciones.mostrarMenuModificarDetalleOrden(detalleOrden);
                System.out.print("Selecciona una opción: ");
                int opcion = Entrada.leerEntero();

                switch (opcion) {
                    case 1 -> detalleOrden.setProductoid(pedirIdProducto());
                    case 2 -> detalleOrden.setCantidad(pedirCantidad());
                    case 3 -> {
                        session.beginTransaction();
                        session.update(detalleOrden);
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

    private Integer pedirOrdenId() {
        int ordenId = 0;
        boolean esValido;

        do{
            System.out.print("Ingrese el id de la orden: ");
            ordenId = Entrada.leerEntero();
            esValido = ValidarDatosOrden.existeOrden(ordenId);
            if(!esValido) {
                System.out.println("La ID orden no existe");
            }
        }while (!esValido);

        return ordenId;
    }

    private Integer pedirDetalleId() {
        int detalleId = 0;
        boolean esValido;

        do{
            System.out.print("Ingrese el id del detalle: ");
            detalleId = Entrada.leerEntero();
            esValido = ValidarDatosDetalleOrden.validarDetalleId(detalleId);
            if(!esValido) {
                System.out.println("La ID del detalle debe ser positivo");
            }
        }while (!esValido);

        return detalleId;
    }

    private Producto pedirIdProducto() {
        Producto producto;
        boolean esValido;
        do {
            System.out.print("Introduce la ID del del producto: ");
            int idProducto = Entrada.leerEntero();

            esValido = ValidarDatosDetalleOrden.validarIdProducto(idProducto);

            if (esValido) {
                producto = CRUDService.obtener(Producto.class, idProducto);

                if (producto == null) {
                    System.out.println("No se encontró un empleado con esa ID.");
                }
            } else {
                producto = null;
            }

        } while (!esValido || producto == null);

        return producto;
    }

    private Integer pedirCantidad() {
        int cantidad = 0;
        boolean esValido;

        do{
            System.out.print("Ingrese la cantidad: ");
            cantidad = Entrada.leerEntero();
            esValido = ValidarDatosDetalleOrden.validarCantidadProductos(cantidad);
            if(!esValido) {
                System.out.println("La Cantidad debe ser positiva");
            }
        }while (!esValido);
        return cantidad;
    }
}