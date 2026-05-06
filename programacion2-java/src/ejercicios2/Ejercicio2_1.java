package ejercicios2;

import java.util.stream.Stream;

public class Ejercicio2_1 {
    public static void main(String[] args) {

        long total = Stream.of(2, 5, 3, 3, 6, 2, 4)
            .distinct()  // elimina duplicados → [2, 5, 3, 6, 4]
            .skip(1)     // saltea el primero → [5, 3, 6, 4]
            .limit(3)    // toma solo 3 → [5, 3, 6]
            .count();    // operación final

        System.out.println("Total de elementos resultantes: " + total);
    }
}