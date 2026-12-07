package unidad_8;

public class PagoEfectivo implements MetodoPago{

    public void pagar(double monto){
        System.out.printf("El pago por: %.2f ha sido registrado en la caja",monto);
    }
}