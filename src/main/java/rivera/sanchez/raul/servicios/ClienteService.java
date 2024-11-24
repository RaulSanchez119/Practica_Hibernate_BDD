package rivera.sanchez.raul.servicios;

import org.hibernate.Session;
import rivera.sanchez.raul.interfaces.ICrudService;
import rivera.sanchez.raul.modelodb.Cliente;
import rivera.sanchez.raul.servicios.validaciones.ValidarDatosCliente;
import rivera.sanchez.raul.view.MenuModificaciones;


public class ClienteService implements ICrudService<Cliente> {

    @Override
    public void alta() {
        Cliente cliente = new Cliente();

        cliente.setId(pedirIdCliente());
        cliente.setCedulaRuc(pedirCedulaRuc());
        cliente.setNombrecia(pedirNombre("nombre de la compañía", 30));
        cliente.setNombrecontacto(pedirNombre("nombre del contacto", 50));
        cliente.setDireccioncli(pedirDireccion());
        cliente.setFax(pedirFax());
        cliente.setEmail(pedirEmail());
        cliente.setCelular(pedirTelefonoMovil());
        cliente.setFijo(pedirFijo());

        CRUDService.guardar(cliente);
    }

    @Override
    public void baja() {
        System.out.print("Introduce la ID del cliente a eliminar: ");
        int idCliente = Entrada.leerEntero();

        if (!ValidarDatosCliente.validarIdClienteBajaModificacion(idCliente)) {
            System.out.println("ID inválida. No se puede proceder con la eliminación.");
            return;
        }

        if (!ValidarDatosCliente.existeCliente(idCliente)) {
            System.out.println("No existe un cliente con esa ID.");
            return;
        }

        CRUDService.eliminar(Cliente.class, idCliente);
    }

    @Override
    public void modificar() {
        System.out.print("Introduce la ID del cliente a modificar: ");
        int idCliente = Entrada.leerEntero();

        if (!ValidarDatosCliente.validarIdClienteBajaModificacion(idCliente)) {
            System.out.println("ID inválida. No se puede proceder con la modificación.");
            return;
        }

        Session session = null;
        Cliente cliente;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            cliente = session.get(Cliente.class, idCliente);

            if (cliente == null) {
                System.out.println("No se encontró el cliente con el ID proporcionado.");
                return;
            }

            boolean salir = false;
            do {
                MenuModificaciones.mostrarMenuModificarCliente(cliente);
                System.out.print("Selecciona una opción: ");
                int opcion = Entrada.leerEntero();

                switch (opcion) {
                    case 1 -> cliente.setCedulaRuc(pedirCedulaRuc());
                    case 2 -> cliente.setNombrecia(pedirNombre("nombre de la compañía", 30));
                    case 3 -> cliente.setNombrecontacto(pedirNombre("nombre del contacto", 50));
                    case 4 -> cliente.setDireccioncli(pedirDireccion());
                    case 5 -> cliente.setFax(pedirFax());
                    case 6 -> cliente.setEmail(pedirEmail());
                    case 7 -> cliente.setCelular(pedirTelefonoMovil());
                    case 8 -> cliente.setFijo(pedirFijo());
                    case 9 -> {
                        session.beginTransaction();
                        session.update(cliente);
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


    //Pedir Datos
    public static int pedirIdCliente() {
        int idCliente;
        boolean esValido;
        do {
            System.out.print("Introduce la ID del cliente: ");
            idCliente = Entrada.leerEntero();
            esValido = ValidarDatosCliente.validarIdCliente(idCliente);
        } while (!esValido);
        return idCliente;
    }

    public static String pedirCedulaRuc() {
        String cedulaRuc;
        boolean esValido;
        do {
            System.out.print("Introduce la cédula o RUC del cliente (10 caracteres): ");
            cedulaRuc = Entrada.leerTexto();
            esValido = ValidarDatosCliente.validarCedulaRuc(cedulaRuc);
        } while (!esValido);
        return cedulaRuc;
    }

    public static String pedirNombre(String campo, int maxLength) {
        String nombre;
        boolean esValido;
        do {
            System.out.printf("Introduce el %s (máximo %d caracteres): ", campo, maxLength);
            nombre = Entrada.leerTexto();
            esValido = ValidarDatosCliente.validarNombre(nombre, maxLength);
        } while (!esValido);
        return nombre;
    }

    public static String pedirDireccion() {
        String direccion;
        boolean esValido;
        do {
            System.out.print("Introduce la dirección del cliente (máximo 50 caracteres): ");
            direccion = Entrada.leerTexto();
            esValido = ValidarDatosCliente.validarDireccion(direccion, 50);
        } while (!esValido);
        return direccion;
    }

    public static String pedirFax() {
        String fax;
        boolean esValido;
        do {
            System.out.print("Introduce el fax del cliente (opcional, máximo 12 caracteres): ");
            fax = Entrada.leerTexto();
            esValido = ValidarDatosCliente.validarFax(fax);
        } while (!esValido);
        return fax;
    }

    public static String pedirEmail() {
        String email;
        boolean esValido;
        do {
            System.out.print("Introduce el correo electrónico del cliente (opcional): ");
            email = Entrada.leerTexto();
            esValido = ValidarDatosCliente.emailVaildo(email);
        } while (!esValido);
        return email;
    }

    public static String pedirTelefonoMovil() {
        String celular;
        boolean esValido;
        do {
            System.out.print("Introduce el teléfono móvil del cliente (opcional, máximo 12 caracteres): ");
            celular = Entrada.leerTexto();
            esValido = ValidarDatosCliente.validarTelefonoMovil(celular);
        } while (!esValido);
        return celular;
    }

    public static String pedirFijo() {
        String fijo;
        boolean esValido;
        do {
            System.out.print("Introduce el teléfono fijo del cliente (opcional, máximo 12 caracteres): ");
            fijo = Entrada.leerTexto();
            esValido = ValidarDatosCliente.validarFijo(fijo);
        } while (!esValido);
        return fijo;
    }
}