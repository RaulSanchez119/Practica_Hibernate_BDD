package rivera.sanchez.raul.view;

import rivera.sanchez.raul.modelodb.*;

public class MenuModificaciones {

    public static void mostrarMenuModificarCliente(Cliente cliente) {;
        System.out.println("\nModificar cliente con id: " + cliente.getId());
        System.out.println("*********************************");
        System.out.println("1. Cédula/RUC");
        System.out.println("2. Nombre de la compañía");
        System.out.println("3. Nombre del contacto");
        System.out.println("4. Dirección");
        System.out.println("5. Fax");
        System.out.println("6. Email");
        System.out.println("7. Móvil");
        System.out.println("8. Teléfono fijo");
        System.out.println("9. Guardar y salir");
        System.out.println("0. Salir sin guardar");
    }

    public static void mostrarMenuModificarEmpleado(Empleado empleado) {
        System.out.println("\nModificar empleado con id: " + empleado.getId());
        System.out.println("*********************************");
        System.out.println("1. Nombre");
        System.out.println("2. Apellido");
        System.out.println("3. Fecha Nacimiento");
        System.out.println("4. Reporta A");
        System.out.println("5. Guardar y salir");
        System.out.println("0. Salir sin guardar");
    }

    public static void mostrarMenuModificarProducto(Producto producto) {
        System.out.println("\nModificar producto con ID: " + producto.getId());
        System.out.println("*********************************");
        System.out.println("1. Proveedor ID");
        System.out.println("2. Categoría ID");
        System.out.println("3. Descripción");
        System.out.println("4. Precio unitario");
        System.out.println("5. Existencias");
        System.out.println("6. Guardar y salir");
        System.out.println("0. Salir sin guardar");
    }

    public static void mostrarMenuModificarCategoria(Categoria categoria) {
        System.out.println("\nModificar categoria con ID: " + categoria.getId());
        System.out.println("*********************************");
        System.out.println("1. Nombre Categoria");
        System.out.println("2. Guardar y salir");
        System.out.println("0. Salir sin guardar");
    }

    public static void mostratMenuModificacionProveedor(Proveedor proveedor) {
        System.out.println("\nModificar proveedor con ID: " + proveedor.getId());
        System.out.println("*****************************************************");
        System.out.println("1. Nombre");
        System.out.println("2. Contacto");
        System.out.println("3. Teléfono móvil");
        System.out.println("4. Teléfono fijo");
        System.out.println("5. Guardar y salir");
        System.out.println("0. Salir sin guardar");
    }

    public static void mostrarMenuModificarOrden(Orden orden) {
        System.out.println("\nModificar orden con ID: " + orden.getId());
        System.out.println("*********************************");
        System.out.println("1. Empleado asociado");
        System.out.println("2. Cliente asociado");
        System.out.println("3. Descuento");
        System.out.println("4. Guardar y salir");
        System.out.println("0. Salir sin guardar");
    }

    public static void mostrarMenuModificarDetalleOrden(DetalleOrden detalleOrden) {
        System.out.println("\nModificar orden con ID: " + detalleOrden.getId());
        System.out.println("*********************************");
        System.out.println("1. Producto ID");
        System.out.println("2. Cantidad");
        System.out.println("3. Guardar y salir");
        System.out.println("0. Salir sin guardar");
    }
}
