package ejercicios3;

public class Ejercicio2_1 {
    static void registrarUsuario(String nombre, int edad) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo o vacío.");
        }
        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa.");
        }
        System.out.println("Usuario registrado: " + nombre + ", edad: " + edad);
    }

    public static void main(String[] args) {
        registrarUsuario("Sara", 25);       // ok
        registrarUsuario("", 30);          // falla por nombre vacío
    }
}