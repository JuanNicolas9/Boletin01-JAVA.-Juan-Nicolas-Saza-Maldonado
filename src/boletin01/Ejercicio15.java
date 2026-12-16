package main.java;

import java.util.Scanner;

public class Ejercicio15 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int numero = 1, max = 0, min = 0;

		for (int i = 0; i < 3; i++) {
			System.out.println("introduce un número: ");
			numero = Integer.valueOf(sc.nextLine());
			if (numero > max) {
				max = numero;
			}
			if (i == 0) {
				min = numero;
			} else if (numero < min) {
				min = numero;
			}
		}
		System.out.println("Máximo: " + max + " Mínimo: " + min);
		sc.close();
	}

}
