package Loops;

import java.util.Scanner;

public class Reto2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("hola dime una palabra y te dire si es palindromo");
        String palabra = scanner.nextLine();

        palabra = palabra.toLowerCase();

        String invertida = "";

        for (int i = palabra.length() - 1; i >= 0; i--) {
            invertida += palabra.charAt(i);
        }

        if (palabra.equals(invertida)) {
            System.out.println("Tu palabra SÍ es palíndromo");
        } else {
            System.out.println("Tu palabra NO es palíndromo");
        }
    }
}