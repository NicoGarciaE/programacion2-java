package ejercicios2;

import java.util.stream.Stream;

public class Ejercicio3_4 {
    public static void main(String[] args) {

        System.out.println("--- Orden natural (alfabético) ---");
        Stream.of("Banana", "Kiwi", "Manzana", "Uva")
            .sorted()
            .forEach(System.out::println);

        System.out.println("\n--- Orden por longitud ---");
        Stream.of("Banana", "Kiwi", "Manzana", "Uva")
            .sorted((a, b) -> a.length() - b.length())
            .forEach(System.out::println);
    }
}