package unidad_7;

public abstract class Vehiculo {
    public int numLlantas;
    public abstract double calcularPeaje();

    public Vehiculo(int numLlantas){
        this.numLlantas = numLlantas;
    }
}
