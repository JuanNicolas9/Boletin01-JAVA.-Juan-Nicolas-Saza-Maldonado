package main.java;

import java.util.Scanner;

public class Ejercicio19 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		double radio = 1;
		do {
			System.out.print("Introduce el radio de una circunferencia: ");
			radio = Double.valueOf(sc.nextLine());
		} while (radio <= 0);
		String eleccion;
		do {
			System.out.print("¿Qué cálculo deseas realizar? (area, longitud, volmen): ");
			eleccion = sc.nextLine();
		} while (!eleccion.equals("area") && !eleccion.equals("longitud") && !eleccion.equals("volumen"));

		if (eleccion.equals("area")) {
			calcularAreaCirculo(radio);
		} else if (eleccion.equals("longitud")) {
			calcularLongitudCirculo(radio);
		} else {
			calcularVolumenEsfera(radio);
		}
	}

	public static void calcularAreaCirculo(double radio) {
		double area = Math.PI * Math.pow(radio, 2);
		System.out.println("El area es de: " + area);
	}

	public static void calcularLongitudCirculo(double radio) {
		double longitud = 2 * Math.PI * radio;
		System.out.println("La longitud es de: " + longitud);
	}

	public static void calcularVolumenEsfera(double radio) {
		double volumen = (4.0 / 3.0) * Math.PI * Math.pow(radio, 3);
		System.out.println("El volumen es de: " + volumen);
	}
}