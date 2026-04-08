package Loops;

import java.util.Scanner;
import java.util.Random;

public class Reto3 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int numero = random.nextInt(10) + 1; // 1 a 10
        int intento = 0;

        System.out.println("¿En qué número estoy pensando?");
        System.out.println("Pista: es un número del 1 al 10");

        while (intento != numero) {
            System.out.print("Ingresa tu intento: ");
            intento = scanner.nextInt();

            if (intento < numero) {
                System.out.println("mi número es mayor");
            } else if (intento > numero) {
                System.out.println("mi número es menor");
            } else {
                System.out.println("esoooo es ese mero");
            }
        }
    }
}