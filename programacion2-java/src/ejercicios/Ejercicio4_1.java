package ejercicios;

import java.util.HashMap;

public class Ejercicio4_1 {
    public static void main(String[] args) {

        // 1. Crear HashMap <ID, Nombre>
        HashMap<Integer, String> usuarios = new HashMap<>();
        usuarios.put(1, "Ana");
        usuarios.put(2, "Bruno");
        usuarios.put(3, "Carlos");

        System.out.println("Usuarios: " + usuarios);

        // 2. Recuperar un nombre por ID
        String nombre = usuarios.get(2);
        System.out.println("\nget(2): " + nombre);

        // 3. Actualizar un nombre existente
        usuarios.replace(2, "Beatriz");
        System.out.println("Después de replace(2, 'Beatriz'): " + usuarios);

        // 4. Eliminar un registro
        usuarios.remove(3);
        System.out.println("Después de remove(3): " + usuarios);
    }
}