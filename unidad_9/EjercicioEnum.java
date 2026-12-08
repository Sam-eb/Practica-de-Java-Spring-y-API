package unidad_9;

public class EjercicioEnum {
    public static void main(String[] args) {
        Jornada miHorario = Jornada.NOCTURNA;
        RecordEstudiante estudiante1 = new RecordEstudiante("sam", 123456789,5);
        System.out.println(miHorario.getHorario());
        System.out.println(estudiante1);
    }
}
