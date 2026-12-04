
import java.util.Scanner;

public class EjercicioNotas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese la nota (usando el punto como separador decimal): ");
        double nota = sc.nextDouble();
        if (nota > 5.0) {
            System.out.println("Nota fuera del rango ( de 0.0 a 5.0)");
        } else if (nota >= 4.5) {
            System.out.println("ESELENTE!");
        } else if (nota >= 3.0) {
            System.out.println("Aprobado");
        } else if (nota >= 0) {
            System.out.println("PAILA");
        } else {
            System.out.println("Nota fuera del rango ( de 0.0 a 5.0)");
        }
        sc.close();
    }
}
