package ejercicios2;

import java.util.Optional;
import java.util.stream.Stream;

public class Ejercicio4_3 {
    public static void main(String[] args) {

        Optional<Integer> suma = Stream.of(1, 2, 3, 4, 5)
            .reduce((a, b) -> a + b);

        System.out.println("Suma total: " + suma.get());
    }
}