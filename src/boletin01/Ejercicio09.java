package boletin01;

import java.util.Scanner;

public class Ejercicio09 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Introduce un carácter: ");
		char caracter = sc.nextLine().charAt(0);

		sc.close();

		clasificarCaracter(caracter);
	}

	public static void clasificarCaracter(char caracter) {
		String mensaje = "";

		if ((caracter >= 'A' && caracter <= 'Z') || caracter == 'Ñ' || caracter == 'Á' || caracter == 'É' || caracter == 'Í' || caracter == 'Ó' || caracter == 'Ú') {
			mensaje = "Letra mayúscula";
		} else if ((caracter >= 'a' && caracter <= 'z') || caracter == 'ñ' || caracter == 'á' || caracter == 'é' || caracter == 'í' || caracter == 'ó' || caracter == 'ú') {
			mensaje = "Letra minúscula";
		} else if (caracter >= '0' && caracter <= '9') {
			mensaje = "Dígito entre 0 y 9";
		} else if (caracter == '.' || caracter == ',' || caracter == ';' || caracter == ':' || caracter == '!' || caracter == '?' || caracter == '¡' || caracter == '¿' || caracter == '-' || caracter == '"' || caracter == '\'') {
			mensaje = "Signo de puntuación";
		} else if (caracter == ' ') {
			mensaje = "Espacio en blanco";
		} else if (caracter == '(' || caracter == ')' || caracter == '{' || caracter == '}') {
			mensaje = "Paréntesis () o llaves {}";
		} else {
			mensaje = "Otro carácter";
		}

		System.out.println(mensaje);
	}
}