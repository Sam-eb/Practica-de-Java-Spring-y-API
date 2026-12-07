package unidad_9;

public record DTOEjemplo(String nombre, double precio, int stock) {
    public DTOEjemplo{
        if(nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        if (precio < 0 ){
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
    }
    public double valorInventario(){ return stock*precio;}
}
