package boletin01;

import java.util.Scanner;

public class Ejercicio10 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		double salarioBase = 1;
		System.out.print("Inserta un salario base válido entre 900 y 5000: ");
		salarioBase = Double.valueOf(sc.nextLine());
		while (salarioBase < 900 || salarioBase > 5000) {
			System.out.print("Error: Inserta un salario base válido entre 900 y 5000: ");
			salarioBase = Double.valueOf(sc.nextLine());
		}

		int antiguedad = 1;
		do {
			System.out.print("Inserta la antiguedad en años válidos: ");
			antiguedad = Integer.valueOf(sc.nextLine());

		} while (antiguedad < 0);

		int horasExtra = 1;
		do {
			System.out.print("Inserta las horas extra válidas: ");
			horasExtra = Integer.valueOf(sc.nextLine());

		} while (horasExtra < 0);

		sc.close();
		calcularSalarioFinal(salarioBase, antiguedad, horasExtra);
	}

	public static void calcularSalarioFinal(double salarioBase, int antiguedad, int horasExtra) {
		double bonificacion = 0;
		if (antiguedad < 5) {
			System.out.println("No hay bonificación");
		} else {
			for (int i = 0; i < antiguedad && bonificacion < 0.20; i++) {
				bonificacion += 0.02;
			}
			bonificacion *= salarioBase;
		}
		double salarioFinal = (salarioBase + bonificacion + horasExtra * 15);
		System.out.println(salarioFinal);
	}
}
