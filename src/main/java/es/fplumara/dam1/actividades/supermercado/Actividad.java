package es.fplumara.dam1.actividades.supermercado;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Actividad {

    public void procesarEscaneos(List<String> escaneos) {

        Set<String> productos = new HashSet<>();

        int repetidos = 0;

        for (String escaneo : escaneos) {

            String producto = escaneo.trim().toLowerCase();

            if (productos.add(producto)) {
                System.out.println("Anadido: " + producto);
            } else {
                System.out.println("Repetido: " + producto);
                repetidos++;
            }
        }
        System.out.println("Total escaneos: " + escaneos.size());
        System.out.println("Total repetidos: " + repetidos);
        System.out.println("Productos distintos: " + productos.size());
        System.out.println("Listado final: " + productos);
    }

}
