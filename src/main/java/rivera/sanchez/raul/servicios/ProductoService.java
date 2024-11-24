package rivera.sanchez.raul.servicios;

import org.hibernate.Session;
import rivera.sanchez.raul.interfaces.ICrudService;
import rivera.sanchez.raul.modelodb.Producto;
import rivera.sanchez.raul.modelodb.Proveedor;
import rivera.sanchez.raul.modelodb.Categoria;
import rivera.sanchez.raul.servicios.validaciones.ValidarDatosProducto;
import rivera.sanchez.raul.view.MenuModificaciones;

public class ProductoService implements ICrudService<Producto> {

    @Override
    public void alta() {
        Producto producto = new Producto();
        producto.setId(pedirIdProducto());
        producto.setDescripcion(pedirDescripcion());
        producto.setPreciounit(pedirPrecioUnit());
        producto.setExistencia(pedirExistencia());
        producto.setProveedorid(pedirProveedor());
        producto.setCategoriaid(pedirCategoria());
        CRUDService.guardar(producto);
    }

    @Override
    public void baja() {
        System.out.print("Introduce la ID del producto a eliminar: ");
        int idProducto = Entrada.leerEntero();
        if (!ValidarDatosProducto.validarIdProductoBajaModificacion(idProducto)) {
            System.out.println("ID inválida. No se puede proceder con la eliminación.");
            return;
        }
        if (!ValidarDatosProducto.existeProducto(idProducto)) {
            System.out.println("No existe un producto con esa ID.");
            return;
        }
        CRUDService.eliminar(Producto.class, idProducto);
    }

    @Override
    public void modificar() {
        System.out.print("Introduce la ID del producto a modificar: ");
        int idProducto = Entrada.leerEntero();
        if (!ValidarDatosProducto.validarIdProductoBajaModificacion(idProducto)) {
            System.out.println("ID inválida. No se puede proceder con la modificación.");
            return;
        }
        Session session = null;
        Producto producto;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            producto = session.get(Producto.class, idProducto);

            if (producto == null) {
                System.out.println("No se encontró el producto con el ID proporcionado.");
                return;
            }

            boolean salir = false;
            do {
                MenuModificaciones.mostrarMenuModificarProducto(producto);
                System.out.print("Selecciona una opción: ");
                int opcion = Entrada.leerEntero();

                switch (opcion) {
                    case 1 -> producto.setProveedorid(pedirProveedor());
                    case 2 -> producto.setCategoriaid(pedirCategoria());
                    case 3 -> producto.setDescripcion(pedirDescripcion());
                    case 4 -> producto.setPreciounit(pedirPrecioUnit());
                    case 5 -> producto.setExistencia(pedirExistencia());
                    case 6 -> {
                        session.beginTransaction();
                        session.update(producto);  // Guardamos los cambios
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

    //Pedir datos producto
    public static int pedirIdProducto() {
        int idProducto;
        boolean esValido;
        do {
            System.out.print("Introduce la ID del producto: ");
            idProducto = Entrada.leerEntero();
            esValido = ValidarDatosProducto.validarIdProducto(idProducto);
        } while (!esValido);
        return idProducto;
    }

    public static String pedirDescripcion() {
        String descripcion;
        boolean esValido;
        do {
            System.out.print("Introduce la descripción del producto: ");
            descripcion = Entrada.leerTexto();
            esValido = ValidarDatosProducto.validarDescripcion(descripcion);
        } while (!esValido);
        return descripcion;
    }

    public static double pedirPrecioUnit() {
        double precioUnit;
        boolean esValido;
        do {
            System.out.print("Introduce el precio unitario del producto: ");
            precioUnit = Entrada.leerReal();
            esValido = ValidarDatosProducto.validarPrecioUnit(precioUnit);
        } while (!esValido);
        return precioUnit;
    }

    public static int pedirExistencia() {
        int existencia;
        boolean esValido;
        do {
            System.out.print("Introduce la cantidad de existencia del producto: ");
            existencia = Entrada.leerEntero();
            esValido = ValidarDatosProducto.validarExistencia(existencia);
        } while (!esValido);
        return existencia;
    }

    public static Proveedor pedirProveedor() {
        Proveedor proveedor = null;
        boolean esValido;
        do {
            System.out.print("Introduce la ID del proveedor: ");
            int idProveedor = Entrada.leerEntero();
            esValido = ValidarDatosProducto.validarProveedor(idProveedor);
            if (esValido) {
                proveedor = CRUDService.obtener(Proveedor.class, idProveedor);
                if (proveedor == null) {
                    System.out.println("No se encontró un proveedor con ese ID.");
                    esValido = false;
                }
            } else {
                System.out.println("ID del proveedor no válido.");
            }
        } while (!esValido);
        return proveedor;
    }

    public static Categoria pedirCategoria() {
        Categoria categoria = null;
        boolean esValido;
        do {
            System.out.print("Introduce la ID de la categoría: ");
            int idCategoria = Entrada.leerEntero();
            esValido = ValidarDatosProducto.validarCategoria(idCategoria);
            if (esValido) {
                categoria = CRUDService.obtener(Categoria.class, idCategoria);
                if (categoria == null) {
                    System.out.println("No se encontró una categoría con ese ID.");
                    esValido = false;
                }
            } else {
                System.out.println("ID de la categoría no válida.");
            }
        } while (!esValido);
        return categoria;
    }
}