package ejercicios;

import java.util.TreeMap;

public class Ejercicio4_2 {
    public static void main(String[] args) {

        // 1. Crear TreeMap <ID, Nombre> — se inserta en desorden a propósito
        TreeMap<Integer, String> usuarios = new TreeMap<>();
        usuarios.put(3, "Carlos");
        usuarios.put(1, "Ana");
        usuarios.put(2, "Bruno");

        System.out.println("TreeMap (ordenado por clave automáticamente):");

        // 2. Recorrer usando keySet()
        for (Integer id : usuarios.keySet()) {
            System.out.println("  ID " + id + " → " + usuarios.get(id));
        }
    }
}