package es.fplumara.dam1.actividades.alumnos;

import java.util.*;

public class Actividad {

    public void procesar(List<Alumno> alumnosEntrada) {
        Set<Alumno> set = new HashSet<>();

        for (Alumno a : alumnosEntrada) {
            set.add(a);
        }

        System.out.println("Intentados: " + alumnosEntrada.size());
        System.out.println("En el Set: " + set.size());

        for (Alumno a : set) {
            System.out.println(a);
        }
    }


}