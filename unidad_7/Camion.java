package unidad_7;

public class Camion extends Vehiculo{
    private double peso;


    public Camion(int numLlantas,double peso){
        super(numLlantas);
        this.peso = peso;
    }
    public double calcularPrecioVascula(double impuesto){
        return this.peso * impuesto;
    }
    public double calcularPeaje(){
        return super.numLlantas * 3.4;
    }
}
