package boletin01;

import java.util.Scanner;

public class Ejercicio08 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Inserta el primer número: ");
		int numero1 = Integer.valueOf(sc.nextLine());

		System.out.println("Inserta el segundo número: ");
		int numero2 = Integer.valueOf(sc.nextLine());

		sc.close();

		comprobarCoprimos(numero1, numero2);
	}

	public static void comprobarCoprimos(int numero1, int numero2) {
		int a = numero1;
		if (a < 0) {
			a = -a;
		}

		int b = numero2;
		if (b < 0) {
			b = -b;
		}

		int menor = a;
		if (b < a) {
			menor = b;
		}

		boolean sonCoprimos = true;

		for (int divisor = 2; divisor <= menor && sonCoprimos; divisor++) {
			if (a % divisor == 0 && b % divisor == 0) {
				sonCoprimos = false;
			}
		}

		System.out.println(sonCoprimos);
	}
}