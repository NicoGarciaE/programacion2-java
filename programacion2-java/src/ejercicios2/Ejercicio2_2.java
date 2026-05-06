package ejercicios2;

import java.util.stream.Stream;

public class Ejercicio2_2 {
    public static void main(String[] args) {

        long cantidad = Stream.of(1, 4, 2, 7, 5, 3, 6)
            .filter(s -> s > 3)                          // solo mayores a 3
            .peek(n -> System.out.println("peek: " + n)) // espía los valores
            .count();                                     // dispara la ejecución

        System.out.println("Cantidad de elementos > 3: " + cantidad);
    }
}