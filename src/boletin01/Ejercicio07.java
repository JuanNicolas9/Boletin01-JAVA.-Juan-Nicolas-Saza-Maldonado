package main.java;

import java.util.Scanner;

public class Ejercicio07 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Inserta el primer numero: ");
		int numero1 = Integer.valueOf(sc.nextLine());

		System.out.println("Inserta el segundo numero: ");
		int numero2 = Integer.valueOf(sc.nextLine());

		sc.close();

		comprobarMultiplos(numero1, numero2);
	}

	public static void comprobarMultiplos(int numero1, int numero2) {
		boolean sonMultiplos = false;
		if (numero2 != 0 && numero1 % numero2 == 0) {
			sonMultiplos = true;
		} else if (numero1 != 0 && numero2 % numero1 == 0) {
			sonMultiplos = true;
		}

		System.out.println(sonMultiplos);
	}
}