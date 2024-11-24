package rivera.sanchez.raul.servicios;

import org.hibernate.Session;
import rivera.sanchez.raul.interfaces.ICrudService;
import rivera.sanchez.raul.modelodb.Categoria;
import rivera.sanchez.raul.servicios.validaciones.ValidarDatosCategoria;
import rivera.sanchez.raul.view.MenuModificaciones;

public class CategoriaService implements ICrudService<Categoria> {

    @Override
    public void alta() {
        Categoria categoria = new Categoria();

        categoria.setId(pedirCategoriaId());
        categoria.setNombrecat(pedirNombreCategoria());

        CRUDService.guardar(categoria);
    }

    @Override
    public void baja() {
        System.out.print("Introduce la ID de la categoría a eliminar: ");
        int categoriaId = Entrada.leerEntero();

        if (!ValidarDatosCategoria.validarIdCategoriaBajaModificacion(categoriaId)) {
            System.out.println("ID inválida. No se puede proceder con la eliminación.");
            return;
        }

        if (!ValidarDatosCategoria.existeCategoria(categoriaId)) {
            System.out.println("No existe una categoría con esa ID.");
            return;
        }

        CRUDService.eliminar(Categoria.class, categoriaId);
    }

    @Override
    public void modificar() {
        System.out.print("Introduce la ID de la categoría a modificar: ");
        int categoriaId = Entrada.leerEntero();

        if (!ValidarDatosCategoria.validarIdCategoriaBajaModificacion(categoriaId)) {
            System.out.println("ID inválida. No se puede proceder con la modificación.");
            return;
        }

        Session session = null;
        Categoria categoria;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            categoria = session.get(Categoria.class, categoriaId);

            if (categoria == null) {
                System.out.println("No se encontró la categoría con el ID proporcionado.");
                return;
            }

            boolean salir = false;
            do {
                MenuModificaciones.mostrarMenuModificarCategoria(categoria);
                System.out.print("Selecciona una opción: ");
                int opcion = Entrada.leerEntero();

                switch (opcion) {
                    case 1 -> categoria.setNombrecat(pedirNombreCategoria());
                    case 2 -> {
                        session.beginTransaction();
                        session.update(categoria);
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

    public int pedirCategoriaId() {
        int categoriaId;
        boolean esValido;
        do {
            System.out.print("Introduce la ID de la categoría: ");
            categoriaId = Entrada.leerEntero();
            esValido = ValidarDatosCategoria.validarIdCategoria(categoriaId);
        } while (!esValido);
        return categoriaId;
    }

    public String pedirNombreCategoria() {
        String nombreCategoria;
        boolean esValido;
        do {
            System.out.print("Introduce el nombre de la categoría (máximo 50 caracteres): ");
            nombreCategoria = Entrada.leerTexto();
            esValido = ValidarDatosCategoria.validarNombreCategoria(nombreCategoria, 50);
        } while (!esValido);
        return nombreCategoria;
    }
}