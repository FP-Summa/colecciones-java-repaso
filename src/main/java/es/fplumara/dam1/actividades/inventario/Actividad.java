package es.fplumara.dam1.actividades.inventario;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Actividad {

    public void procesarMovimientos(List<String> movimientos) {
        Map<String, Integer> inventario = new HashMap<>();

        for (String mov : movimientos) {

            String[] partes = mov.split(" ");
            String producto = partes[0];
            int cambio = Integer.parseInt(partes[1]);

            int stockActual = inventario.getOrDefault(producto, 0);
            int nuevoStock = stockActual + cambio;

            if (nuevoStock < 0) {
                System.out.println("AVISO: stock insuficiente de " + producto + " (se ajusta a 0)");
                nuevoStock = 0;
            }

            inventario.put(producto, nuevoStock);
        }

        System.out.println("\n--- INVENTARIO FINAL ---");
        for (String p : inventario.keySet()) {
            System.out.println(p + " → " + inventario.get(p));
        }
    }
}
