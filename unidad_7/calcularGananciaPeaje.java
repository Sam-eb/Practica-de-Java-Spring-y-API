package unidad_7;

public class calcularGananciaPeaje {
    public void main(String[] Args) {
        Vehiculo[] historialVehiculos = {
                new Moto(2, 125),
                new Camion(8, 2000),
                new Carro(4, 2, "Automatico"),
                new Camion(12, 2000),
                new Camion(20, 1200)
        };
        double cobroPeaje = 0;

        for (Vehiculo vehiculo: historialVehiculos){
            cobroPeaje += vehiculo.calcularPeaje();
        }

        System.out.printf("Total facturado en el peaje: %.2f",cobroPeaje);
    }
}
