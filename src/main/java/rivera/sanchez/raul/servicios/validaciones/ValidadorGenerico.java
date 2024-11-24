package rivera.sanchez.raul.servicios.validaciones;

import rivera.sanchez.raul.servicios.StaticData;

public class ValidadorGenerico {

    public static boolean esOpcionValida(int opcionElegida, int opcionMaxima) {
        return opcionElegida >= StaticData.OPCION_SALIDA_MENU && opcionElegida <= opcionMaxima;
    }

}
