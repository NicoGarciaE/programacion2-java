package ejercicios4;

public class Ejercicio1_2 {
    // static → pertenece a la clase, no a objetos individuales
    // final  → su valor no puede reasignarse
    public static final int MAX_CONEXIONES = 10;

    static void mostrarMaximo() {
        System.out.println("Máximo de conexiones permitidas: " + MAX_CONEXIONES);
        // MAX_CONEXIONES = 20; // ← error de compilación: es final
    }

    public static void main(String[] args) {
        mostrarMaximo();
        // Se accede sin crear instancia porque es static
        System.out.println("Acceso directo: " + Ejercicio1_2.MAX_CONEXIONES);
    }
}