package ejercicios2;

import java.util.Optional;
import java.util.stream.Stream;

public class Ejercicio4_2 {
    public static void main(String[] args) {

        Optional<Integer> resultado = Stream.of(1, 3, 5, 4, 7, 2)
            .filter(n -> n % 2 == 0)  // solo pares
            .findFirst();

        if (resultado.isPresent()) {
            System.out.println("Primer par encontrado: " + resultado.get());
        } else {
            System.out.println("No se encontró ningún par.");
        }
    }
}