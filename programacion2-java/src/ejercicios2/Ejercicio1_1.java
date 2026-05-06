package ejercicios2;

import java.util.function.*;

public class Ejercicio1_1 {
    public static void main(String[] args) {

        // 1. Predicate: devuelve true si el número es par
        Predicate<Integer> esPar = n -> n % 2 == 0;
        System.out.println("¿4 es par? " + esPar.test(4));
        System.out.println("¿7 es par? " + esPar.test(7));

        // 2. Function: toma un String y devuelve su longitud
        Function<String, Integer> longitud = s -> s.length();
        System.out.println("\nLongitud de 'Hola': " + longitud.apply("Hola"));

        // 3. Consumer: imprime el número recibido
        Consumer<Integer> imprimir = n -> System.out.println("Número: " + n);
        imprimir.accept(42);

        // 4. Supplier: devuelve un número aleatorio
        Supplier<Double> aleatorio = () -> Math.random();
        System.out.println("\nNúmero aleatorio: " + aleatorio.get());
    }
}