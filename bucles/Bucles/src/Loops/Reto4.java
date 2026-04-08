package Loops;

import java.util.Scanner;

public class Reto4 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa tu edad: ");
        int edad = scanner.nextInt();

        System.out.print("Ingresa tus ingresos mensuales: ");
        double ingresos = scanner.nextDouble();

        double prima = 0;

        // calcular con la edad
        if (edad > 70) {
            prima = 500;
        } else if (edad >= 50) {
            prima = 400;
        } else if (edad >= 30) {
            prima = 250;
        } else {
            prima = 100;
        }

        // aumento
        if (ingresos >= 300) {
            prima = prima * 1.10; // +10%
        } else {
            prima = prima * 1.05; // +5%
        }

        // total
        System.out.println("Tu prima mensual es: $" + prima);
    }
}
