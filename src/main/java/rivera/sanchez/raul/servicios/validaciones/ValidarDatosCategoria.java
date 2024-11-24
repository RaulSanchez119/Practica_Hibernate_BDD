package rivera.sanchez.raul.servicios.validaciones;

import rivera.sanchez.raul.modelodb.Categoria;
import rivera.sanchez.raul.servicios.CRUDService;

public class ValidarDatosCategoria {

    public static boolean validarIdCategoria(int categoriaId) {
        return categoriaId > 0;
    }

    public static boolean validarIdCategoriaBajaModificacion(int categoriaId) {
        return categoriaId > 0;
    }

    public static boolean existeCategoria(int categoriaId) {
        Categoria categoria = CRUDService.obtener(Categoria.class, categoriaId);
        return categoria != null;
    }

    public static boolean validarNombreCategoria(String nombreCategoria, int maxLength) {
        return nombreCategoria != null && !nombreCategoria.trim().isEmpty() && nombreCategoria.length() <= maxLength;
    }
}