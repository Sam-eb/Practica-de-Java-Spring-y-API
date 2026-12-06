package unidad_7;

public class Carro extends Vehiculo {
    public int numPuertas;
    public String tipoMotor;
    public boolean polarizado = false;

    public Carro(int numLlantas, int numPuertas, String tipoMotor){
        super(numLlantas);
        this.numPuertas = numPuertas;
        this.tipoMotor = tipoMotor;
    }

    public void aplicarPolarizado(){
        this.polarizado = true;
    }

    @Override 
    public double calcularPeaje(){
        return this.numLlantas*1.30;
    }
}
