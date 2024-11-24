package rivera.sanchez.raul.view;

import rivera.sanchez.raul.servicios.StaticData;

public class MenuView {

    public static void mostrarMenuPrincipal() {
        System.out.println("\nMenu Principal");
        System.out.println("******************");
        System.out.println(StaticData.OPCION_ALTAS + ". Gestionar altas");
        System.out.println(StaticData.OPCION_BAJAS + ". Gestionar bajas");
        System.out.println(StaticData.OPCION_MODIFICACION + ". Gestionar modificacion");
        System.out.println(StaticData.OPCION_SALIDA_MENU + ". SALIR");
    }

    public static void mostrarMenuAltas() {
        System.out.println("\nMenu Altas");
        System.out.println("*************");
        System.out.println(StaticData.ALTAS_EMPLEADOS + ". Alta empleado");
        System.out.println(StaticData.ALTAS_PROVEEDORES + ". Alta proveedor");
        System.out.println(StaticData.ALTAS_CATEGORIAS + ". Alta categoria");
        System.out.println(StaticData.ALTAS_CLIENTES + ". Alta clientes");
        System.out.println(StaticData.ALTAS_ORDENES + ". Alta orden");
        System.out.println(StaticData.ALTAS_PRODUCTOS + ". Alta productos");
        System.out.println(StaticData.ALTAS_DETALLE_ORDENES + ". Alta detalle orden");
        System.out.println(StaticData.OPCION_SALIDA_MENU + ". SALIR");
    }

    public static void mostrarMenuBajas() {
        System.out.println("\nMenu Bajas");
        System.out.println("*************");
        System.out.println(StaticData.BAJAS_EMPLEADOS + ". Baja empleado");
        System.out.println(StaticData.BAJAS_PROVEEDORES + ". Baja proveedor");
        System.out.println(StaticData.BAJAS_CATEGORIAS + ". Baja categoria");
        System.out.println(StaticData.BAJAS_CLIENTES + ". Baja clientes");
        System.out.println(StaticData.BAJAS_ORDENES + ". Baja orden");
        System.out.println(StaticData.BAJAS_PRODUCTOS + ". Baja productos");
        System.out.println(StaticData.BAJAS_DETALLE_ORDENES + ". Baja detalle orden");
        System.out.println(StaticData.OPCION_SALIDA_MENU + ". SALIR");
    }

    public static void mostrarMenuModificacion() {
        System.out.println("\nMenu Modificaciones");
        System.out.println("************************");
        System.out.println(StaticData.MODIFICAR_EMPLEADOS + ". Modificar empleado");
        System.out.println(StaticData.MODIFICAR_PROVEEDORES + ". Modificar proveedor");
        System.out.println(StaticData.MODIFICAR_CATEGORIAS + ". Modificar categoria");
        System.out.println(StaticData.MODIFICAR_CLIENTES + ". Modificar clientes");
        System.out.println(StaticData.MODIFICAR_ORDENES + ". Modificar orden");
        System.out.println(StaticData.MODIFICAR_PRODUCTOS + ". Modificar productos");
        System.out.println(StaticData.MODIFICAR_DETALLE_ORDENES + ". Modificar detalle orden");
        System.out.println(StaticData.OPCION_SALIDA_MENU + ". SALIR");
    }
}
