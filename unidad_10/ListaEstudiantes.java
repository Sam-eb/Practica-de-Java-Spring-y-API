package unidad_10;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import unidad_9.RecordEstudiante;
import unidad_9.Jornada;

public class ListaEstudiantes {
    public static void main(String[] args) {

        List<RecordEstudiante> ListaEstudiantes = new ArrayList<>();
        List<String> nombres = new ArrayList<>(Arrays.asList("Samuel", "Ana", "Miguel", "Jose", "David", "Jeronimo"));
        List<Jornada> horarios = new ArrayList<>(Arrays.asList(Jornada.DIURNA, Jornada.NOCTURNA));
        System.out.println(horarios);
        Random selector = new Random();
        Map<Integer, Jornada> listaJornadas = new HashMap<>();
        for (int i = 0; i < 15; i++) {
            int cedula = selector.nextInt(9999999, 999999999);
            Jornada horario = horarios.get((selector.nextBoolean() ? 1 : 0));
            ListaEstudiantes.add(
                    new RecordEstudiante(
                            nombres.get(selector.nextInt(0, nombres.size())),
                            cedula,
                            selector.nextInt(0, 5)));
            listaJornadas.put(cedula, horario);
        }

        System.out.printf("Lista original: %n");
        for (RecordEstudiante estudiante : ListaEstudiantes) {
            System.out.println(estudiante);
        }
        Comparator<RecordEstudiante> comp = Comparator.comparing(RecordEstudiante::nota);

        ListaEstudiantes.sort(comp);
        System.out.printf("%n%nLista ordenada: %n");
        for (RecordEstudiante estudiante : ListaEstudiantes) {
            System.out.println(estudiante);
        }
        int numDiurna = 0;
        int numNocturna = 0;
        for (int cedula: listaJornadas.keySet()){
            if (listaJornadas.get(cedula)  == Jornada.DIURNA){
                numDiurna ++;
            } else numNocturna++;
        }
        System.out.printf("%nNumero de personas en la jornada diurna: %d%n", numDiurna);
        System.out.printf("Numero de personas en la jornada nocturna: %d", numNocturna);
    }

}
