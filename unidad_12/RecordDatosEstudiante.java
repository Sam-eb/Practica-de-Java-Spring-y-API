package unidad_12;

import java.util.List;
import java.util.Map;

import unidad_9.Jornada;
import unidad_9.RecordEstudiante;

public record RecordDatosEstudiante(
    List<RecordEstudiante> listaEstudiantes,
    Map<Integer, Jornada> listaJornadas) {
}
