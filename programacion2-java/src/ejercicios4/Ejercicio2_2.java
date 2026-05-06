package ejercicios4;

class Usuario {
    String nombre;
    int edad;

    // Constructor por defecto
    Usuario() {
        this.nombre = "Sin nombre";
        this.edad = 0;
    }

    // Constructor con nombre
    Usuario(String nombre) {
        this.nombre = nombre;
        this.edad = 0;
    }

    // Constructor con nombre y edad
    Usuario(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    // Sobrecarga de métodos
    void actualizarPerfil(String correo) {
        System.out.println(nombre + ": correo actualizado a " + correo);
    }

    void actualizarPerfil(String correo, int telefono) {
        System.out.println(nombre + ": correo=" + correo + ", tel=" + telefono);
    }
}

public class Ejercicio2_2 {
    public static void main(String[] args) {
        Usuario u1 = new Usuario();
        Usuario u2 = new Usuario("Ana");
        Usuario u3 = new Usuario("Bruno", 30);

        u2.actualizarPerfil("ana@mail.com");
        u3.actualizarPerfil("bruno@mail.com", 1155551234);
    }
}