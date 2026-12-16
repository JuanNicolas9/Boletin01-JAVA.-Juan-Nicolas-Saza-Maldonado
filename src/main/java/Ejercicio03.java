package main.java;

import java.util.Scanner;

public class Ejercicio03 {

	public static void main(String[] args) {
		Scanner scanner1 = new Scanner(System.in);
		
		int numero = 1;
		int mayor = 0;
		while (numero<100) {
			System.out.println("Inserta números menores a 100");
			numero = Integer.valueOf(scanner1.nextLine());
			if (numero > mayor && numero < 100){
				mayor=numero;
			}
		}
		System.out.println("Límite mayor a cien alcanzado, el número mayor es: "+ mayor);
		
		scanner1.close();
		
	}

}
