package ejercicios;

import java.util.ArrayDeque;

public class Ejercicio3_2 {
    public static void main(String[] args) {

        // 1. Crear ArrayDeque
        ArrayDeque<String> deque = new ArrayDeque<>();

        // 2. Agregar elementos en ambos extremos
        deque.addLast("Centro");
        deque.addFirst("Inicio");
        deque.addLast("Final");

        System.out.println("Deque: " + deque);

        // 3. Recuperar y eliminar de los extremos
        String primero = deque.removeFirst();
        System.out.println("removeFirst(): " + primero);
        System.out.println("Deque después: " + deque);

        String ultimo = deque.removeLast();
        System.out.println("removeLast(): " + ultimo);
        System.out.println("Deque después: " + deque);
    }
}
