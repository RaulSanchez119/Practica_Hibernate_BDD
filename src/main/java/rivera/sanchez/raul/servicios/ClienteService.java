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
        cliente.setNombrecia(PedirDatosGenericos.pedirNombre("nombre de la compañía", 30));
        cliente.setNombrecontacto(PedirDatosGenericos.pedirNombre("nombre del contacto", 50));
        cliente.setDireccioncli(pedirDireccion());
        cliente.setFax(PedirDatosGenericos.pedirNumeroTelefonoOFax("fax del cliente", 9));
        cliente.setEmail(pedirEmail());
        cliente.setCelular(PedirDatosGenericos.pedirNumeroTelefonoOFax("teléfono móvil del cliente", 9));
        cliente.setFijo(PedirDatosGenericos.pedirNumeroTelefonoOFax("fijo del cliente", 9));

        CRUDService.guardar(cliente);
    }

    @Override
    public void baja() {
        int idCliente;
        boolean idValida;

        do {
            System.out.print("Introduce la ID del cliente a eliminar: ");
            idCliente = Entrada.leerEntero();

            idValida = ValidarDatosCliente.validarIdClienteBajaModificacion(idCliente, "eliminacion");
        } while (!idValida);

        if (!ValidarDatosCliente.existeCliente(idCliente)) {
            System.out.println("No existe un cliente con esa ID.");
            return;
        }

        CRUDService.eliminar(Cliente.class, idCliente);
    }

    @Override
    public void modificar() {
        int idCliente;
        boolean idValida;

        do {
            System.out.print("Introduce la ID del cliente a modificar: ");
            idCliente = Entrada.leerEntero();

            idValida = ValidarDatosCliente.validarIdClienteBajaModificacion(idCliente, "modificación");

        } while (!idValida);

        Session session = null;
        Cliente cliente;
        try {
            session = CRUDService.getSession();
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
                    case 2 -> cliente.setNombrecia(PedirDatosGenericos.pedirNombre("nombre de la compañía", 30));
                    case 3 -> cliente.setNombrecontacto(PedirDatosGenericos.pedirNombre("nombre del contacto", 50));
                    case 4 -> cliente.setDireccioncli(pedirDireccion());
                    case 5 -> cliente.setFax(PedirDatosGenericos.pedirNumeroTelefonoOFax("fax del cliente", 12));
                    case 6 -> cliente.setEmail(pedirEmail());
                    case 7 -> cliente.setCelular(PedirDatosGenericos.pedirNumeroTelefonoOFax("teléfono móvil del cliente", 12));
                    case 8 -> cliente.setFijo(PedirDatosGenericos.pedirNumeroTelefonoOFax("teléfono móvil del cliente", 12));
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

    public static String pedirEmail() {
        String email;
        boolean esValido;
        do {
            System.out.print("Introduce el correo electrónico del cliente (0 para no introducir email): ");
            email = Entrada.leerTexto();

            if(email.equals("0")) {
                esValido = true;
                email = null;
            } else {
                esValido = ValidarDatosCliente.emailVaildo(email);
            }
        } while (!esValido);
        return email;
    }
}