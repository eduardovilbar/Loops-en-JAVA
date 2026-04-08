
package Loops;

import java.util.Scanner;

public class While {
    public static void main(String[] args) {
//        int contador = 1;
//        while ( contador <= 10){
//            System.out.println("el contador es: " + contador);
//            contador ++;
//
//        }
        // do while
//        int contador = 1;
//
//        do {
//            System.out.println(contador);
//            contador++;
//        } while (contador <= 5);

        Scanner scanner = new Scanner(System.in);
        int opcion;
    do {

    System.out.println("menu");
    System.out.println("1. opcion 1");
    System.out.println("2: opcion 2");
    System.out.println("3. salir");

    opcion = scanner.nextInt();

    switch (opcion) {
        case 1:
            System.out.println("Haz elegido la opcion 1");
            break;
        case 2:
            System.out.println("Haz elegido la opcion 2");
            break;
        case 3:
            System.out.println("saliendo del programa");
            break;
        default:
            System.out.println("opcion no valida");

        }
    }while (opcion != 3 );

        }
}
