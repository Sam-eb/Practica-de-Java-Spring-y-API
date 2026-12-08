package unidad_11;

public class SaldoInsuficienteException extends RuntimeException{
    public SaldoInsuficienteException(double saldo, double monto ){
        super("Saldo insuficiente, saldo actual: " + saldo + " monto: " +monto);
    }
}