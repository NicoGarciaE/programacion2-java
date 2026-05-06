package ejercicios;

import java.util.ArrayList;
import java.util.Collections;

class Empleado implements Comparable<Empleado> {
    String nombre;
    int edad;

    Empleado(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    // Orden natural: por edad
    @Override
    public int compareTo(Empleado otro) {
        return this.edad - otro.edad;
    }

    @Override
    public String toString() {
        return nombre + " (" + edad + " años)";
    }
}

public class Ejercicio5_1 {
    public static void main(String[] args) {

        ArrayList<Empleado> empleados = new ArrayList<>();
        empleados.add(new Empleado("Carlos", 35));
        empleados.add(new Empleado("Ana", 28));
        empleados.add(new Empleado("Bruno", 42));

        System.out.println("Antes de ordenar: " + empleados);

        Collections.sort(empleados); // usa compareTo() → ordena por edad

        System.out.println("Después de sort() por edad: " + empleados);
    }
}