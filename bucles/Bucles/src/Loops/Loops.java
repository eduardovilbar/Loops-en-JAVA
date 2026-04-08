package Loops;

public class Loops {
    public static void main(String[] args) {
        //ciclo for
        for (int i = 0; i <= 10; i++) {
            // operaciones
            System.out.println("contador: " + i);
        }
        String name ="eduardo";
        for (int i = 0; i < name.length(); i++) {
            char caracter = name.charAt(i);
            System.out.println("el caracter es:" + caracter);
            
        }

    }
}
