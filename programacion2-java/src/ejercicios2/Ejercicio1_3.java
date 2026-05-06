package ejercicios2;

import java.util.function.*;

public class Ejercicio1_3 {
    public static void main(String[] args) {

        // ToIntFunction en lugar de Function<String, Integer>
        ToIntFunction<String> longitud = s -> s.length();
        System.out.println("Longitud de 'Java': " + longitud.applyAsInt("Java"));

        // IntPredicate en lugar de Predicate<Integer>
        IntPredicate esPar = n -> n % 2 == 0;
        System.out.println("¿6 es par? " + esPar.test(6));
        System.out.println("¿9 es par? " + esPar.test(9));
    }
}