package unidad_6;

import unidad_11.SaldoInsuficienteException;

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
        if (monto > this.saldo) throw new SaldoInsuficienteException(this.saldo,monto);
        this.saldo -= monto;
    }

    @Override 
    public String toString(){
        return "Cuenta Bancaria{titular= '" + titular +"', saldo = " + saldo +"}";
    }
}
