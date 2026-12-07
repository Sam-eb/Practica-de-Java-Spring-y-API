package unidad_9;

public class EjemploDTO {
    public void main(String[] args){
    DTOEjemplo ejemplo = new DTOEjemplo("prueba1", 1100, 10);
    System.out.println(ejemplo);
    System.out.println(ejemplo.nombre());
    System.out.println(ejemplo.valorInventario());
    DTOEjemplo ejemplo2 = new DTOEjemplo(".", 0, 0);
    System.out.println(ejemplo2);
    }
}
