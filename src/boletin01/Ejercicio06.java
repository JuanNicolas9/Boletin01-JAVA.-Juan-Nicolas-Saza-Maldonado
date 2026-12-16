package boletin01;

import java.util.Scanner;

public class Ejercicio06 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Inserta el dividendo: ");
		int numero1 = Integer.valueOf(sc.nextLine());

		System.out.println("Inserta el divisor: ");
		int numero2 = Integer.valueOf(sc.nextLine());

		sc.close();

		calcularModulo(numero1, numero2);
	}

	public static void calcularModulo(int numero1, int numero2) {
		if (numero2 == 0) {
			System.out.println("Error: no se puede dividir entre 0.");
			return;
		}

		int resto;
		if (numero1 < 0) {
			resto = -numero1;
		} else {
			resto = numero1;
		}

		int divisor;
		if (numero2 < 0) {
			divisor = -numero2;
		} else {
			divisor = numero2;
		}

		while (resto >= divisor) {
			resto -= divisor;
		}

		if (numero1 < 0) {
			resto = -resto;
		}

		System.out.println("El modulo es: " + resto);
	}
}