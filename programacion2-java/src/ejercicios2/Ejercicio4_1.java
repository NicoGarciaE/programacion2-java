package ejercicios2;

import java.util.stream.Stream;

public class Ejercicio4_1 {
    public static void main(String[] args) {

        boolean alguno = Stream.of(2, 5, 7, 3, 6, 2, 3)
            .anyMatch(n -> n > 5);
        System.out.println("¿Alguno > 5? " + alguno);

        boolean todos = Stream.of(2, 5, 7, 3, 6, 2, 3)
            .allMatch(n -> n > 0);
        System.out.println("¿Todos > 0? " + todos);

        boolean ninguno = Stream.of(2, 5, 7, 3, 6, 2, 3)
            .noneMatch(n -> n > 10);
        System.out.println("¿Ninguno > 10? " + ninguno);
    }
}