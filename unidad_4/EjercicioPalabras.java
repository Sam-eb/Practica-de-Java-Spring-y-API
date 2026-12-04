import java.util.Scanner;

public class EjercicioPalabras {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese la frase que desea analizar: ");
        String frase = " " + sc.nextLine().strip();
        int palabras = 0;
        int numVocales = 0;
        String vocales = "aeiou";
        int j = 1;
        for (int i = 0; i < frase.length(); i++) {
            if (vocales.contains(frase.substring(i,j))) {
                numVocales++;
            }
            if (j <= frase.length()) {
                if (frase.substring(i,j).isBlank() && !frase.substring(j,j+1).isBlank() ) {
                    palabras++;
                }
                j++;
            }
        }

        StringBuilder rev = new StringBuilder();
        frase = frase.replaceAll("\\s+","").replaceAll("[^\\dA-Za-z ]", "");
        rev.append(frase);
        System.out.printf("Número de palabras: %d%n", palabras);
        System.out.printf("Número de vocales: %d%n", numVocales);
        System.out.printf("La frase es palindroma? %s%n", frase.equals(rev.reverse().toString()));
        sc.close();
    }
}
