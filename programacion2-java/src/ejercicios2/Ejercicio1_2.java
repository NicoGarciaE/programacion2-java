package ejercicios2;

import java.util.Arrays;
import java.util.List;

public class Ejercicio1_2 {
    public static void main(String[] args) {

        List<String> textos = Arrays.asList("Banana", "Kiwi", "Manzana", "Uva", "Pera");
        System.out.println("Antes: " + textos);

        // Lambda que implementa Comparator: ordena por longitud
        textos.sort((a, b) -> a.length() - b.length());

        System.out.println("Después (por longitud): " + textos);
    }
}