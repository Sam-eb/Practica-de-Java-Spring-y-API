package unidad_6;

public class CuentaBancaria {
    private String titular;
    private double saldo;
    
    public CuentaBancaria(String titular, double saldo){
        this.titular = titular;
        this.saldo = saldo;
    }

    public void depositar(double deposito){
        if (deposito<= 0) throw new IllegalArgumentException("El deposito debe ser mayor a 0");
        this.saldo += deposito;
    }

    public void retirar(double monto){
        if (monto > this.saldo) throw new IllegalArgumentException("Saldo insuficiente");
        this.saldo -= monto;
    }

    @Override 
    public String toString(){
        return "Cuenta Bancaria{titular= '" + titular +"', saldo = " + saldo +"}";
    }
}
