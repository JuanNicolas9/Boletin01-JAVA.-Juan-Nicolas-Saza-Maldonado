package main.java;

import java.util.Scanner;

public class Ejercicio18 {

	public static void main(String[] args) {

		Scanner sc = new Scanner (System.in);
		System.out.print("Introduce la cantidad de números a mostrar por pantalla: ");
		int cantidad = Integer.valueOf(sc.nextLine());
		int a = 1, b = 1, c = 0;
		System.out.println(a);
		for (int i = 1; i < cantidad; i++) {
			c = a + b;
			a = b;
			b = c;
			System.out.println(a);
		}
	}

}
