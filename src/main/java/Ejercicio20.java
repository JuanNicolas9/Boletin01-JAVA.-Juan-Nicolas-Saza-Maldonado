package main.java;


import java.util.Scanner;

public class Ejercicio20 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String msg1 = "", msg2 = "", msg3 = "";
		int opcion = 0;

		do {
			mostrarMenuPrincipal();
			System.out.print("Elige una opción: ");
			opcion = Integer.valueOf(sc.nextLine());

			if (opcion == 1) {
				int total = contarMensajes(msg1, msg2, msg3);
				System.out.println("Número de mensajes almacenados: " + total);
			} else if (opcion == 2) {
				System.out.println("\n--- CONSULTAR MENSAJE ---");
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

					if (accion == 1) {
						if (numMensaje == 1) {
							oirMensaje(msg1, 1);
						} else if (numMensaje == 2) {
							oirMensaje(msg2, 2);
						} else {
							oirMensaje(msg3, 3);
						}
					} else if (accion == 2) {
						if (numMensaje == 1) {
							msg1 = borrarMensaje();
						} else if (numMensaje == 2) {
							msg2 = borrarMensaje();
						} else {
							msg3 = borrarMensaje();
						}
						System.out.println("Mensaje número " + numMensaje + " borrado (si existía)");
					} else {
						System.out.println("Opción no válida");
					}
				} else {
					System.out.println("Error: número de mensaje no válido");
				}
			} else if (opcion == 3) {
				if (msg1.length() == 0) {
					System.out.print("Introduce el nuevo mensaje: ");
					msg1 = sc.nextLine();
					System.out.println("Mensaje guardado en la posición 1.");
				} else if (msg2.length() == 0) {
					System.out.print("Introduce el nuevo mensaje: ");
					msg2 = sc.nextLine();
					System.out.println("Mensaje guardado en la posición 2");
				} else if (msg3.length() == 0) {
					System.out.print("Introduce el nuevo mensaje: ");
					msg3 = sc.nextLine();
					System.out.println("Mensaje guardado en la posición 3");
				} else {
					System.out.println("Buzón completo");
				}
			} else if (opcion == 4) {
				msg1 = borrarMensaje();
				msg2 = borrarMensaje();
				msg3 = borrarMensaje();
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
		System.out.println("\n--- CONTESTADOR GIMNASIO JACAFIT ---");
		System.out.println("1. Consultar número de mensajes");
		System.out.println("2. Consultar mensaje");
		System.out.println("3. Añadir mensaje");
		System.out.println("4. Borrar todos los mensajes");
		System.out.println("5. Salir");
	}

	public static int contarMensajes(String m1, String m2, String m3) {
		int contador = 0;
		if (m1.length() > 0) {
			contador += 1;
		}
		if (m2.length() > 0) {
			contador += 1;
		}
		if (m3.length() > 0) {
			contador += 1;
		}
		return contador;
	}

	public static void oirMensaje(String mensaje, int numMensaje) {
		if (mensaje.length() == 0) {
			System.out.println("Error: el mensaje número " + numMensaje + " no existe.");
		} else {
			System.out.println("Reproduciendo mensaje " + numMensaje + ": " + mensaje);
		}
	}

	public static String borrarMensaje() {
		return "";
	}
}