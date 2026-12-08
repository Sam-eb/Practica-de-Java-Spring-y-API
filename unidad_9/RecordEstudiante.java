package unidad_9;

public record RecordEstudiante(String nombre, int cedula, double nota) {
    public RecordEstudiante{
        if (nombre== null || nombre.isBlank()){
            throw new IllegalArgumentException("El nombre es obligatorio.");
        }
        if ( nota < 0){
            throw new IllegalArgumentException("La nota debe ser igual o mayor a 0");
        }
        if (nota > 5){
            throw new IllegalArgumentException("La nota debe ser igual o menor a 5.");
        }
    }
}
