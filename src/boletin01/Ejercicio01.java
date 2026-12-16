package main.java;

import java.util.Scanner;

public class Ejercicio01 {

	public static void main(String[] args) {
		
		Scanner scanner1 = new Scanner(System.in);

		int numero1 = 1;
		do {
			System.out.println("Introduce un número válido: ");
			numero1 = Integer.valueOf(scanner1.nextLine());
		}while (numero1<0);
		
		int numero2 = 1;
		do {
			System.out.println("Introduce otro número válido: ");
			numero2 = Integer.valueOf(scanner1.nextLine());
		}while (numero2<0);
		scanner1.close();
		
		if (numero1>numero2) {
			/*
			for (int i = numero2;i<=numero1;i++) {
				System.out.println(i);
				}
				*/
			
			int i = numero2;
			while (i<=numero1) {
				System.out.println(i);
				i++;
				}
			}
		else {
			for (int i =numero1;i<=numero2;i++) {
				System.out.println(i);
			}
			/*
			int i = numero2;
			while (i<=numero1) {
				System.out.println(i);
				i++;
			*/
		}

	}
}
