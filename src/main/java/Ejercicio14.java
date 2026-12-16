package main.java;

import java.util.Scanner;

public class Ejercicio14 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		int numero = 1;
		do {
			System.out.print("Ingresa un numero positivo: ");
			numero = Integer.valueOf(sc.nextLine());
			if (numero > 0) {
				System.out.println("Con Math.pow: " + (int) Math.pow(numero, 2));
				System.out.println(("Sin Math.pow: " + numero * numero));
			}
		} while (numero > 0);
		System.out.println("Numero menor o igual a 0 introducido, fin del programa");
	}
}
