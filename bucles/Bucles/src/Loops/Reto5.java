package Loops;

import java.util.Scanner;

public class Reto5 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        System.out.print("Ingresa tu usuario: ");
        String usuario = scanner.nextLine();

        System.out.print("Ingresa tu contraseña: ");
        String password = scanner.nextLine();

        double saldo = 1000; // saldo inicial
        int opcion;

        // menu
        do {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Ingresar dinero");
            System.out.println("3. Retirar dinero");
            System.out.println("4. Consultar movimientos");
            System.out.println("5. Convertir divisas");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");

            opcion = scanner.nextInt();

            switch (opcion) {

                case 1:
                    System.out.println("Tu saldo es: $" + saldo);
                    break;

                case 2:
                    System.out.print("¿Cuánto quieres ingresar? ");
                    double ingreso = scanner.nextDouble();
                    saldo += ingreso;
                    System.out.println("Dinero ingresado correctamente");
                    break;

                case 3:
                    System.out.print("¿Cuánto quieres retirar? ");
                    double retiro = scanner.nextDouble();

                    if (retiro <= saldo) {
                        saldo -= retiro;
                        System.out.println("Retiro exitoso");
                    } else {
                        System.out.println("No tienes suficiente dinero");
                    }
                    break;

                case 4:
                    System.out.println("Función en construcción 😅");
                    break;

                case 5:
                    System.out.println("Función en construcción 😅");
                    break;

                case 0:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida");
            }

        } while (opcion != 0);
    }
}