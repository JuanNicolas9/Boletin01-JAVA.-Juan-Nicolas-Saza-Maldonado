package boletin01;

import java.util.Scanner;

public class Ejercicio04 {

	public static void main(String[] args) {
		Scanner scanner1 = new Scanner(System.in);
		int numero = 1;
		int mayor = 0;
		int cont = 0;
		int promedio = 0;
		while (numero > 0 && numero < 10000) {
			System.out.println("Inserta números en el rango [0, 10_000");
			numero = Integer.valueOf(scanner1.nextLine());
			cont++;
			if (numero > mayor && numero < 100) {
				mayor = numero;
				promedio += numero;
			}
		}

		System.out.println(cont + "números fueron insertados," + mayor + " con un máximo de" + mayor
				+ "y un promedio de: " + promedio / cont);
	}

}
