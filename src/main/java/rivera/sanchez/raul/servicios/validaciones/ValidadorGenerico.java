package rivera.sanchez.raul.servicios.validaciones;

import rivera.sanchez.raul.servicios.StaticData;

import java.util.Objects;

public class ValidadorGenerico {

    public static boolean esOpcionValida(int opcionElegida, int opcionMaxima) {
        return opcionElegida >= StaticData.OPCION_SALIDA_MENU && opcionElegida <= opcionMaxima;
    }

    public static boolean validarId(int id) {
        return id > 0;
    }

    public static boolean validarNombre(String nombre, int maxLength) {
        boolean esValido = true;

        String caracteresPermitidos = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\-\\s]+$";

        if (nombre == null || nombre.trim().isEmpty() || nombre.length() > maxLength || !nombre.matches(caracteresPermitidos)) {
            System.out.println("El nombre es inválido. Asegúrate de no usar caracteres especiales o números y que no exceda " + maxLength + " caracteres.");
            esValido = false;
        }

        return esValido;
    }

    public static boolean validarNumeroTelefonoOFax(String campo, String mensaje, int maxLength) {
        boolean esValido = true;

        if (campo.equals("0") || campo.trim().isEmpty()) {
            esValido = true;
        }else if (!campo.matches("^\\d{9}$")) {
            System.out.printf("El %s debe contener exactamente %d dígitos numéricos.\n", mensaje, maxLength);
            esValido = false;
        }

        return esValido;
    }
}