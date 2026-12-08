package unidad_6;

import unidad_11.SaldoInsuficienteException;

public class Banco {
    public static void main(String[] args){
        CuentaBancaria cuenta1 = new CuentaBancaria("Sam", 2000);
        try{
            cuenta1.retirar(3000);
        }
        catch (SaldoInsuficienteException e){
            System.out.println(e);
        }
    }
}
