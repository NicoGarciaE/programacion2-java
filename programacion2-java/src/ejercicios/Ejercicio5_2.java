package ejercicios;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class ComparadorPorNombre implements Comparator<Empleado> {
    @Override
    public int compare(Empleado a, Empleado b) {
        // Orden alfabético por nombre
        return a.nombre.compareTo(b.nombre);
    }
}

public class Ejercicio5_2 {
    public static void main(String[] args) {

        ArrayList<Empleado> empleados = new ArrayList<>();
        empleados.add(new Empleado("Carlos", 35));
        empleados.add(new Empleado("Ana", 28));
        empleados.add(new Empleado("Bruno", 42));

        System.out.println("Antes de ordenar: " + empleados);

        // Ordenar con el Comparator externo (por nombre)
        Collections.sort(empleados, new ComparadorPorNombre());

        System.out.println("Después de sort() por nombre: " + empleados);
    }
}