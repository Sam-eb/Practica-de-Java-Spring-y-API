package unidad_9;

public enum Plan {
    BASICO(0), PREMIUN(49_900), EMPRESARIAL(199_990);

    private final int precioMensual;

    Plan(int precioMensual){this.precioMensual =precioMensual;}

    public int getPrecioMensual(){return this.precioMensual;}
    public boolean esGratis(){return this.precioMensual == 0;}

    public static void main(String[] args) {
        System.out.println(Plan.PREMIUN.getPrecioMensual());
    }
}


