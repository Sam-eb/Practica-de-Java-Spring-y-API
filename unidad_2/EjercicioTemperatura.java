import java.util.Scanner;

public class EjercicioTemperatura {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese la temperatura en grados Cellsius (use la coma): ");
        double cTemp = sc.nextDouble();
        double fTemp = cTemp * 9/5 + 32;
        System.out.printf("La temperatura %.2f en Farenheint es: %.2f",cTemp,fTemp);
        sc.close();
    }
}
