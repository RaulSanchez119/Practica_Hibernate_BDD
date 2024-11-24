package rivera.sanchez.raul.app;

import rivera.sanchez.raul.controlador.MenuController;
import rivera.sanchez.raul.servicios.Entrada;
import rivera.sanchez.raul.servicios.StaticData;
import rivera.sanchez.raul.view.MenuView;

/**
 * Hello world!
 *
 */
public class App
{
    public static void main( String[] args )
    {
        int opcion = -1;

        do{
            MenuView.mostrarMenuPrincipal();
            opcion = MenuController.pideOpcionMenu(StaticData.OPCION_MODIFICACION);
            MenuController.gestionarOpcionMenuPrincipal(opcion);
        }while(opcion != StaticData.OPCION_SALIDA_MENU);
    }
}