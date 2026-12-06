package unidad_7;

public class Moto extends Vehiculo{

    public int cilindraje;

    public Moto(int numLlantas, int cilindraje){
        super(numLlantas);
        this.cilindraje = cilindraje;
    }

    public double calcularPeaje(){
        return 0;
    }
}