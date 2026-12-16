package boletin01;

import java.util.Scanner;

public class Ejercicio12 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int numero1 = 1;
		do {
			System.out.println("Inserta un numero valido: ");
			numero1 = Integer.valueOf(sc.nextLine());
		} while (numero1 <= 0);

		int numero2 = 2;
		do {
			System.out.println("Ingresa otro numero valido");
			numero2 = Integer.valueOf(sc.nextLine());
		} while (numero2 <= 0);

		sc.close();
		boolean amigos = sonAmigos(numero1, numero2);
		System.out.println(amigos);
	}

	public static boolean sonAmigos(int numero1, int numero2) {
		int suma1 = 0;
		int suma2 = 0;
		boolean bandera = true;
		if (numero1 == numero2){
			bandera = false;
		}
		for (int i = 1; i < numero1; i++) {
			if (numero1 % i == 0) {
				suma1 += i;
			}
		}
		for (int j = 1; j < numero2; j++) {
			if (numero2 % j == 0) {
				suma2 += j;
			}
		}
		if (!(suma1 == numero2 && suma2 == numero1)) {
			bandera = false;
		}
		return bandera;
	}
}

