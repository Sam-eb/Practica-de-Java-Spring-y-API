import java.util.Scanner;

public class EjercicioProducto {
    public static void main(String[] args){
        final double IVA = 0.19;
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese el precio de un producto: (en pesos colombianos) ");
        double precio = sc.nextDouble();

        System.out.printf("El subtotal es: %.0f%n", precio);
        System.out.printf("El IVA del producto es: %.2f %n", precio * IVA);
        System.out.printf("El total es: %.2f%n", precio + precio * IVA);
        sc.close();
    }
}
