import java.util.Arrays;
import java.util.Random;

public class EjecicioNotas2 {
    public static void main(String[] args) {
        Random randomNotes = new Random();
        double[] notas = randomNotes.doubles(5, 0.1, 5).toArray();
        double total = 0;
        double min = Double.POSITIVE_INFINITY;
        double max = Double.POSITIVE_INFINITY * -1;
        for (double nota : notas) {
            if (nota < min) {
                min = nota;
            }
            if (nota > max) {
                max = nota;
            }
            total += nota;
        }
        System.out.print("Las notas son: ");
        System.out.print(Arrays.toString(notas));
        System.out.printf("%nLa nota mínima es %.2f%n", min);
        System.out.printf("La nota máxima es %.2f%n", max);
        System.out.printf("El promedio de las notas es: %.2f%n", total / notas.toString().length());
    }
}
