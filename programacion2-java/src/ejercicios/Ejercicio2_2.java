package ejercicios;

import java.util.LinkedList;
import java.util.List;

public class Ejercicio2_2 {
    public static void main(String[] args) {

        // 1. Crear lista inmutable con List.of()
        List<String> inmutable = List.of("Rojo", "Verde", "Azul");
        System.out.println("Lista inmutable: " + inmutable);

        // 2. Intentar agregar un elemento → lanza excepción
        try {
            inmutable.add("Amarillo");
        } catch (UnsupportedOperationException e) {
            System.out.println("Error esperado: no se puede modificar una lista inmutable");
        }

        // 3. Crear LinkedList a partir de la lista inmutable
        LinkedList<String> enlazada = new LinkedList<>(inmutable);
        System.out.println("\nLinkedList creada: " + enlazada);

        // 4. Insertar en el medio (índice 1)
        enlazada.add(1, "Blanco");
        System.out.println("Después de insertar 'Blanco' en índice 1: " + enlazada);
    }
}