package Loops;

import java.util.Scanner;
import java.util.Random;

public class Reto1 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("bienvenido a la rifa");
        System.out.println("cuantos van a participar? ");
        int numeroAzar = scanner.nextInt();

        int ganador = random.nextInt(numeroAzar) + 1;

        System.out.println("El ganador es el número: " + ganador);



    }
}
