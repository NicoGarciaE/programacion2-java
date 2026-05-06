package ejercicios2;

import java.util.Arrays;
import java.util.List;

public class Ejercicio3_3 {
    public static void main(String[] args) {

        List<List<String>> datos = Arrays.asList(
            Arrays.asList("Ana", "Juan", "Lu"),
            Arrays.asList("Maria", "Pedro", "Alejandro")
        );

        long conMasDe4 = datos.stream()
            .flatMap(l -> l.stream())       // aplana en un solo Stream
            .filter(s -> s.length() > 4)    // filtra nombres con más de 4 letras
            .count();

        System.out.println("Nombres con más de 4 caracteres: " + conMasDe4);
    }
}