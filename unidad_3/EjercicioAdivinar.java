import java.util.Random;
import java.util.Scanner;

public class EjercicioAdivinar {
    public static void main(String[] args) {
        Random randomNumber = new Random();
        Scanner sc = new Scanner(System.in);

        int numeroDorado = randomNumber.nextInt(1, 101);

        System.out.println("Ingrese un número ENTERO del 1 al 100");
        int numeroUsuario = sc.nextInt();
        int intentos = 1;

        while (!(numeroDorado == numeroUsuario)) {
            intentos++;
            if (numeroUsuario > numeroDorado) {
                System.out.printf("El número dorado es menor que: %d %n", numeroUsuario);
            } else {
                System.out.printf("El número dorado es mayor que: %d %n", numeroUsuario);
            }
            System.out.println("Ingrese un número ENTERO del 1 al 100");
            numeroUsuario = sc.nextInt();

        }
        System.out.printf("LO HAS ADIVINADO, EL NÚMERO DORADO ES: %d%n", numeroDorado);
        System.out.printf("Total intentos: %d", intentos);
        sc.close();
    }
}
