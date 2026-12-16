package main.java;

import java.util.Scanner;

public class Ejercicio16 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner (System.in);
		int mayorPares = 0, sumaImpares = 0, numero = 1, cont = 0, contImpares = 0;
		do {
			System.out.print("Introduce números positivos: ");
			numero = Integer.valueOf(sc.nextLine());
			cont ++;
			if (numero % 2 == 0 && numero > mayorPares) {
				mayorPares = numero;
			} else if (numero % 2 != 0) {
				sumaImpares += numero;
				contImpares++;
			}
		} while (numero >= 0);
		System.out.println("Se han introducido: " + (cont - 1) + " números. El mayor de los pares es: " + mayorPares + " La media de los impares es: " + (sumaImpares / (contImpares)));
	}

}
