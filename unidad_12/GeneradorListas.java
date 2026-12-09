package unidad_12;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import unidad_9.Jornada;
import unidad_9.RecordEstudiante;

public class GeneradorListas{

    public static RecordDatosEstudiante GenerarListas(){
        List<RecordEstudiante> listaEstudiantes = new ArrayList<>();
        List<String> nombres = new ArrayList<>(Arrays.asList("Samuel", "Ana", "Miguel", "Jose", "David", "Jeronimo"));
        List<Jornada> horarios = new ArrayList<>(Arrays.asList(Jornada.DIURNA, Jornada.NOCTURNA));
        Random selector = new Random();
        Map<Integer, Jornada> listaJornadas = new HashMap<>();
        for (int i = 0; i < 15; i++) {
            int cedula = selector.nextInt(9999999, 999999999);
            Jornada horario = horarios.get((selector.nextBoolean() ? 1 : 0));
            listaEstudiantes.add(
                    new RecordEstudiante(
                            nombres.get(selector.nextInt(0, nombres.size())),
                            cedula,
                            selector.nextInt(0, 6)));
            listaJornadas.put(cedula, horario);
        }
        RecordDatosEstudiante datos = new RecordDatosEstudiante(listaEstudiantes,listaJornadas);
        return datos;
    }
}