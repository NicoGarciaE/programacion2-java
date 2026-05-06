package ejercicios2;

import java.util.stream.Stream;

public class Ejercicio3_2 {
    public static void main(String[] args) {

        int totalLetras = Stream.of("Juan", "Maria", "Ana")
            .mapToInt(s -> s.length()) // Stream<String> → IntStream
            .sum();                    // suma todos los int

        System.out.println("Total de letras: " + totalLetras);
    }
}