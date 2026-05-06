package ejercicios;

import java.util.Arrays;

public class Ejercicio1_2 {
    public static void main(String[] args) {

        // 1. Arreglo de nombres desordenados
        String[] nombres = {"Luis", "Analia", "Nicolas", "Bruno", "Pedro"};

        System.out.println("Antes de ordenar:");
        System.out.println("  " + Arrays.toString(nombres));

        // 2. Ordenar ascendente
        Arrays.sort(nombres);

        System.out.println("\nDespués de ordenar:");
        System.out.println("  " + Arrays.toString(nombres));

        // 3. Buscar un nombre con binarySearch (el arreglo ya está ordenado)
        String buscar = "Carlos";
        int posicion = Arrays.binarySearch(nombres, buscar);

        System.out.println("\nBuscando: " + buscar);
        System.out.println("  Encontrado en el índice: " + posicion);
    }
}