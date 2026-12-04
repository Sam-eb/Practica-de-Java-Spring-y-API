import java.util.Scanner;

public class Saludo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("¿Cómo te llamas? ");
        String nombre = sc.nextLine();

        System.out.println("¿Cuantos años tienes? ");
        int edad = sc.nextInt();

        System.out.printf("Hola %s, el proximo año tendrás %d años%n", nombre, edad + 1);
        sc.close();

    }
}
