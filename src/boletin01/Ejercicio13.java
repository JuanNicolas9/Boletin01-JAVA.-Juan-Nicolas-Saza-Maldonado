package boletin01;

import java.util.Scanner;

public class Ejercicio13 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int numero;
		do {
			System.out.println("inserta un numero valido");
			numero = Integer.valueOf(sc.nextLine());
		} while (numero <= 0);

		boolean perfecto = esPerfecto(numero);
		System.out.println(perfecto);
	}

	public static boolean esPerfecto(int numero) {
		int suma = 0;
		for (int i = 1; i < numero; i++) {
			if (numero % i == 0) {
				suma += i;
			}
		}
		return suma == numero;
	}
}
