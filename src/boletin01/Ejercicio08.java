package main.java;

import java.util.Scanner;

public class Ejercicio08 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Inserta el primer número: ");
		int numero1 = Integer.valueOf(sc.nextLine());

		System.out.print("Inserta el segundo número: ");
		int numero2 = Integer.valueOf(sc.nextLine());

		sc.close();

		comprobarCoprimos(Math.abs(numero1), Math.abs(numero2));
	}

	public static void comprobarCoprimos(int numero1, int numero2) {
		
		int menor = numero1;
		if (numero2 < numero1) {
			menor = numero2;
		}

		boolean sonCoprimos = true;

		for (int divisor = 2; divisor <= menor && sonCoprimos; divisor++) {
			if (numero1 % divisor == 0 && numero2 % divisor == 0) {
				sonCoprimos = false;
			}
		}

		System.out.println(sonCoprimos);
	}
}