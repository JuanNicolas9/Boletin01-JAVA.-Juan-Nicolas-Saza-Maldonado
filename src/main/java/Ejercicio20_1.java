package main.java;

import java.util.Scanner;

public class Ejercicio20_1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] buzon = new String[3];
        int opcion = 0;

        do {
            mostrarMenuPrincipal();
            System.out.print("Elige una opción: ");
            opcion = Integer.valueOf(sc.nextLine());

            if (opcion == 1) {
                int total = contarMensajes(buzon);
                System.out.println("Número de mensajes almacenados: " + total);
            } else if (opcion == 2) {
                gestionarConsultaMensaje(sc, buzon);
            } else if (opcion == 3) {
                anadirMensaje(sc, buzon);
            } else if (opcion == 4) {
                borrarTodosLosMensajes(buzon);
                System.out.println("Se han borrado todos los mensajes.");
            } else if (opcion == 5) {
                System.out.println("Saliendo del contestador...");
            } else {
                System.out.println("Opción no válida. Inténtalo de nuevo.");
            }
        } while (opcion != 5);

        sc.close();
    }

    public static void mostrarMenuPrincipal() {
        System.out.println("\nCONTESTADOR GIMNASIO JACAFIT");
        System.out.println("1. Consultar número de mensajes");
        System.out.println("2. Consultar mensaje");
        System.out.println("3. Añadir mensaje");
        System.out.println("4. Borrar todos los mensajes");
        System.out.println("5. Salir");
    }

    public static void gestionarConsultaMensaje(Scanner sc, String[] buzon) {
        System.out.println("\nCONSULTAR MENSAJE");
        System.out.println("1. Mensaje número 1");
        System.out.println("2. Mensaje número 2");
        System.out.println("3. Mensaje número 3");
        System.out.print("Selecciona un mensaje (1-3): ");
        int numMensaje = Integer.valueOf(sc.nextLine());

        if (numMensaje >= 1 && numMensaje <= 3) {
            System.out.println("1. Oír");
            System.out.println("2. Borrar");
            System.out.print("Selecciona una acción (1-2): ");
            int accion = Integer.valueOf(sc.nextLine());

            int indice = numMensaje - 1;
            if (accion == 1) {
                oirMensaje(buzon, indice, numMensaje);
            } else if (accion == 2) {
                borrarMensaje(buzon, indice);
                System.out.println("Mensaje número " + numMensaje + " borrado (si existía).");
            } else {
                System.out.println("Opción no válida.");
            }
        } else {
            System.out.println("Error: número de mensaje no válido.");
        }
    }

    public static int contarMensajes(String[] buzon) {
        int contador = 0;
        for (int i = 0; i < buzon.length; i++) {
            if (buzon[i] != null) {
                contador = contador + 1;
            }
        }
        return contador;
    }

    public static void oirMensaje(String[] buzon, int indice, int numMensaje) {
        if (buzon[indice] == null) {
            System.out.println("Error: el mensaje número " + numMensaje + " no existe.");
        } else {
            System.out.println("Reproduciendo mensaje " + numMensaje + ": " + buzon[indice]);
        }
    }

    public static void borrarMensaje(String[] buzon, int indice) {
        buzon[indice] = null;
    }

    public static void anadirMensaje(Scanner sc, String[] buzon) {
        int huecoLibre = buscarPrimerHuecoLibre(buzon);
        if (huecoLibre == -1) {
            System.out.println("Buzón completo");
        } else {
            System.out.print("Introduce el nuevo mensaje: ");
            String nuevoMensaje = sc.nextLine();
            buzon[huecoLibre] = nuevoMensaje;
            System.out.println("Mensaje guardado en la posición " + (huecoLibre + 1) + ".");
        }
    }

    public static int buscarPrimerHuecoLibre(String[] buzon) {
        int posicion = 0;
        int i = 0;
        while (i < buzon.length && posicion == -1) {
            if (buzon[i] == null) {
                posicion = i;
            }
            i = i + 1;
        }
        return posicion;
    }

    public static void borrarTodosLosMensajes(String[] buzon) {
        for (int i = 0; i < buzon.length; i++) {
            buzon[i] = null;
        }
    }
}