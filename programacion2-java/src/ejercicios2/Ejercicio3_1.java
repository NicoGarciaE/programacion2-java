package ejercicios2;

import java.util.stream.Stream;

public class Ejercicio3_1 {
    public static void main(String[] args) {

        Stream.of("Juan", "Maria", "Ana")
            .map(s -> s.toUpperCase())
            .forEach(System.out::println);
    }
}