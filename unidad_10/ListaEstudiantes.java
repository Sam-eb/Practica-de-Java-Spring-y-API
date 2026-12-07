package unidad_10;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

import unidad_9.RecordEstudiante;

public class ListaEstudiantes {
    public static void main(String[] args) {
        List<RecordEstudiante> ListaEstudiantes = new ArrayList<>();
        List<String> nombres = new ArrayList<>(Arrays.asList("Samuel", "Ana", "Miguel", "Jose", "David", "Jeronimo"));
        Random selector = new Random();
        for (int i = 0; i < 15; i++) {
            ListaEstudiantes.add(
                    new RecordEstudiante(nombres.get(selector.nextInt(0, nombres.size())), selector.nextInt(0, 5)));
        }
        System.out.println("Lista original: ");
        for (RecordEstudiante estudiante : ListaEstudiantes) {
            System.out.println(estudiante);
        }
        Comparator<RecordEstudiante> comp = Comparator.comparing(RecordEstudiante::nota);
        ListaEstudiantes.sort(comp);
        System.out.println("Lista ordenada: ");
        for (RecordEstudiante estudiante : ListaEstudiantes) {
            System.out.println(estudiante);
        }

    }

}
