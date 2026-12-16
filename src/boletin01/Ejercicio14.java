package boletin01;

import java.util.Scanner;

public class Ejercicio14 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int numero = 1;
		do {
			System.out.print("Ingresa un numero positivo: ");
			numero = Integer.valueOf(sc.nextLine());
			if (numero > 0) {
				System.out.println((int) Math.pow(numero, 2));
			}
		} while (numero > 0);
		System.out.println("Numero menor o igual a 0 introducido, fin del programa");
	}
}
