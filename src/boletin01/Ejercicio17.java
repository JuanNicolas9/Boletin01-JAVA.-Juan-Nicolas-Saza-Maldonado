package main.java;

import java.util.Scanner;

public class Ejercicio17 {

	public static void main(String[] args) {

		Scanner sc = new Scanner (System.in);
		System.out.print("Introduce la cantidad de números que quieres insertar: ");
		int cantidad = Integer.valueOf(sc.nextLine());
		int numero = 0, suma = 0, producto = 1, cont = 0;
		for (int i = 1; i <= cantidad; i++) {
			do {
				System.out.print("Introduce números positivos: ");
				numero = Integer.valueOf(sc.nextLine());
			} while (numero <= 0);
			cont++;
			suma += numero;
			producto *= numero;
		}
	System.out.println("La suma es: " + suma + " El producto es: "+ producto + " La media es: "+ (suma/cont));
	}

}
