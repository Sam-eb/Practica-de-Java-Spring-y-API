package unidad_8;

public class PagoTarjeta implements MetodoPago {

    public void pagar(double monto) {
        System.out.println("Acerque la tarjeta al datafono.");
        System.out.printf("El pago por: %.2f ha sido registrado en la caja", monto);
    }
}
