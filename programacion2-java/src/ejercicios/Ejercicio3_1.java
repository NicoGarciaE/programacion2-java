package ejercicios;

import java.util.HashSet;

public class Ejercicio3_1 {
    public static void main(String[] args) {

        // 1. Crear HashSet e intentar agregar el mismo número 3 veces
        HashSet<Integer> conjunto = new HashSet<>();
        conjunto.add(42);
        conjunto.add(42);
        conjunto.add(42);

        System.out.println("Conjunto después de 3 add(42): " + conjunto);
        System.out.println("Tamaño (size): " + conjunto.size()); // debe ser 1

        // 2. Verificar si existe un número
        System.out.println("\n¿Contiene 42? " + conjunto.contains(42));
        System.out.println("¿Contiene 99? " + conjunto.contains(99));

        // 3. Eliminar el elemento
        conjunto.remove(42);
        System.out.println("\nDespués de remove(42): " + conjunto);
        System.out.println("Tamaño final: " + conjunto.size());
    }
}