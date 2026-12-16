package main.java;

import java.util.Scanner;

public class Ejercicio02 {

	public static void main(String[] args) {
		Scanner scanner1 = new Scanner(System.in);

		int base = 1;
		do {
			System.out.println("Introduce un número válido para la base: ");
			base = Integer.valueOf(scanner1.nextLine());
		} while (base < 0);

		int numero = 1;
		do {
			System.out.println("Introduce otro número válido: ");
			numero = Integer.valueOf(scanner1.nextLine());
		} while (numero < 0);
		
		mostrarMultiplos (base,numero);
		scanner1.close();
	}
		
	public static void mostrarMultiplos(int base, int numero) {

		int cont = 0;
		while (cont>10) {
			if (base % numero == 0) {
				System.out.println(base);
				cont++;
			}
			base++;
		}
	}

}
