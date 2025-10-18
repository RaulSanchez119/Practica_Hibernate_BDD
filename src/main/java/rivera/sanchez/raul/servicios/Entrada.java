package rivera.sanchez.raul.servicios;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Entrada {
    private static Scanner sc;

    static {
        sc = new Scanner(System.in);
    }

    public Entrada() {
    }

    public static String leerTexto() {
        String texto;
        do {
            texto = sc.nextLine();
        } while(texto.isBlank());
        return texto;
    }

    public static int leerEntero() {
        int numero = 0;
        boolean esValido = false;

        do {
            try {
                numero = Integer.parseInt(leerTexto().split(" ")[0]);
                esValido = true;
            } catch (NumberFormatException e) {
                System.out.print("Entrada inválida. Por favor, introduce un número entero válido: ");
            }
        } while (!esValido);

        return numero;
    }


    public static double leerReal() {
        double numero = 0;
        boolean esValido = false;

        do {
            try {
                numero = Double.parseDouble(leerTexto().split(" ")[0]);
                esValido = true;
            } catch (NumberFormatException e) {
                System.out.print("Entrada inválida. Por favor, introduce un número real válido: ");
            }
        } while (!esValido);

        return numero;
    }

    public static LocalDate leerFecha() {
        String fechaStr;
        LocalDate fecha = null;
        boolean esValido = false;

        do {
            fechaStr = leerTexto();
            try {

                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                fecha = LocalDate.parse(fechaStr, formatter);
                esValido = true;
            } catch (DateTimeParseException e) {
                System.out.print("Fecha inválida. Por favor, introduce la fecha en el formato YYYY-MM-DD: ");
            }
        } while (!esValido);

        return fecha;
    }
}