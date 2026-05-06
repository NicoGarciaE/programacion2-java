package ejercicios2;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class Persona {
    private int dni;
    private String nombre;

    Persona(int dni, String nombre) {
        this.dni = dni;
        this.nombre = nombre;
    }

    public int getDni() { return dni; }
    public String getNombre() { return nombre; }
}

public class Ejercicio4_4 {
    public static void main(String[] args) {

        // Parte 1: distinct + collect a List
        List<Integer> sinDuplicados = Stream.of(1, 2, 2, 3, 3, 3, 4)
            .distinct()
            .collect(Collectors.toList());
        System.out.println("Lista sin duplicados: " + sinDuplicados);

        // Parte 2: collect a Map con clase Persona
        List<Persona> personas = List.of(
            new Persona(11111111, "Ana"),
            new Persona(22222222, "Bruno"),
            new Persona(33333333, "Carlos")
        );

        Map<Integer, String> mapa = personas.stream()
            .collect(Collectors.toMap(p -> p.getDni(), p -> p.getNombre()));

        System.out.println("\nMapa DNI → Nombre:");
        mapa.forEach((dni, nombre) -> System.out.println("  " + dni + " → " + nombre));
    }
}