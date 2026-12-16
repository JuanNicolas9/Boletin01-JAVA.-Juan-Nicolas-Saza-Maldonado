package boletin01;

import java.util.Scanner;

public class Ejercicio05 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Inserta un numero: ");
		int numero1 = Integer.valueOf(sc.nextLine());
		
		System.out.println("Inserta otro numero: ");
		int numero2 = Integer.valueOf(sc.nextLine());
		
		sc.close();
		
		calcularMultiplicacion(numero1,numero2);
	}
		
		
		public static void calcularMultiplicacion(int numero1,int numero2) {
		int positivo1;
		int positivo2;
		if (numero1<0) {
		    positivo1 = -numero1;
		}
		else {
			positivo1 = numero1;
		}
		if (numero2<0) {
			positivo2 = -numero2;
		}
		else {
			positivo2 = numero2;
		}
		
		int producto = 0;
		for (int i = 1; i <= positivo2; i++) {
			producto += positivo1;
		}
		
		if ((numero1<0 && numero2>0) || (numero1>0 && numero2<0)) {
			producto = -producto;
		}
		System.out.println(producto);
		}
	}
