package unidad_8;

public class Caja {
    private MetodoPago metodoPago;

    public Caja(MetodoPago metodoPago){
        this.metodoPago = metodoPago;
    }

    public void pagar(double monto){
        metodoPago.pagar(monto);
        System.out.printf("%nPago confirmado%n");
    }
}
