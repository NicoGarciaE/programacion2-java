package ejercicios;

import java.util.ArrayList;

public class Ejercicio2_1 {
    public static void main(String[] args) {

        // 1. Crear ArrayList y agregar 3 elementos
        ArrayList<String> lista = new ArrayList<>();
        lista.add("Manzana");
        lista.add("Banana");
        lista.add("Naranja");

        System.out.println("Lista inicial: " + lista);

        // 2. Actualizar el segundo elemento (índice 1)
        lista.set(1, "Pera");
        System.out.println("Después de set() en índice 1: " + lista);

        // 3. Recuperar el primer elemento (índice 0)
        String primero = lista.get(0);
        System.out.println("Primer elemento con get(0): " + primero);

        // 4. Eliminar el último elemento
        lista.remove(lista.size() - 1);
        System.out.println("Después de remove() del último: " + lista);
    }
}