package unidad_12;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import unidad_9.RecordEstudiante;

public class RegistroEstudiantes {
    public static void main(String[] args) {
        
    
    RecordDatosEstudiante datosEstudiantes = GeneradorListas.GenerarListas();
    List<RecordEstudiante> listaEstudiantes = datosEstudiantes.listaEstudiantes();
    List<RecordEstudiante> aprobados = listaEstudiantes.stream()
            .filter(s -> s.nota() > 3)
            .toList();
    double promedioGeneral = listaEstudiantes.stream()
            .mapToDouble(s -> s.nota())
            .sum() / listaEstudiantes.size();
    int mejorEstudiante = listaEstudiantes.stream()
            .sorted(Comparator.comparing(RecordEstudiante::nota))
            .map(RecordEstudiante::cedula)
            .toList().get(0);
    
    String nombres = listaEstudiantes.stream()
    .map(RecordEstudiante::nombre)
    .collect(Collectors.joining(","))
    .toString().toUpperCase();

    System.out.println("Aprobados");
    System.out.println(aprobados);
    System.out.printf("%nPromedio General: %.2f", promedioGeneral);
    System.out.printf("%nMejor estudiante: %d%n", mejorEstudiante);
    System.out.println("Nombres en mayuscula y separados por coma: ");
    System.out.println(nombres);
    }
}
