package boletin01;

import java.util.Scanner;

public class Ejercicio11 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int numero1 = 1;
		do {
			System.out.print("Inserta un entero positivo: ");
			numero1 = Integer.valueOf(sc.nextLine());
		} while (numero1 < 0);

		int n = 1;
		do {
			System.out.print("ingresa los n números siguientes al anterior para sumarlos: ");
			n = Integer.valueOf(sc.nextLine());
		} while (n < 0);

		sc.close();
		calcularSuma(numero1, n);
	}

	public static void calcularSuma(int numero1, int n) {
		int suma = 0;
		for (int i = 0; i < n; i++) {
			numero1 += 1;
			suma += numero1;
		}
		System.out.println(suma);
	}
}