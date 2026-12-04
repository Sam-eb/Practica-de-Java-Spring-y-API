package unidad_5;

import java.lang.reflect.Array;
import java.util.Scanner;

public class EjercicioEsPrimo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese hasta que número buscar primos: ");
        int n = sc.nextInt();
        EjercicioEsPrimo.EsPrimo(n);
        sc.close();
    }

    public static void EsPrimo(int n) {
        System.out.println("El 2 es primo");
        for (int m = 3; m <= n; m++) {
            boolean siEsPrimo = true;
            for (int i =2; i*i <= m ; i++) {
                if ( m%i == 0){
                    siEsPrimo = false;
                    break;
                }

            }
            System.out.printf(siEsPrimo ? "El "+m+" es primo %n" : "");
        }
    }
}
