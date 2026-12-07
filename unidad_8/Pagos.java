package unidad_8;

public class Pagos {
    public void main(String[] args){

        Caja registrador = new Caja(new PagoEfectivo());
        Caja registrador2= new Caja(new PagoTarjeta());

        registrador.pagar(200000);
        registrador2.pagar(100000);
    }
}
