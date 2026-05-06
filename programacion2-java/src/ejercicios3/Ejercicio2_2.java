package ejercicios3;

public class Ejercicio2_2 {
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
        try {
            registrarUsuario("Carlos", -5); // dispara la excepción de edad
        } catch (IllegalArgumentException e) {
            // captura específica, no catch(Exception e) genérico
            System.out.println("Error de validación: " + e.getMessage());
        }
    }
}
