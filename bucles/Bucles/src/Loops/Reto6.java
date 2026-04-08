package Loops;

public class Reto6 {
    public static void main(String[] args) {

        int anterior = 0;
        int actual = 1;

        while (anterior <= 100) {
            System.out.print(anterior + " ");

            int siguiente = anterior + actual;

            anterior = actual;
            actual = siguiente;
        }
    }
}
