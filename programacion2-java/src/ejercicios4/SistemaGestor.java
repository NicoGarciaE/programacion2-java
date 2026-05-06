package ejercicios4;

/**
 * SistemaGestor es la clase principal encargada de coordinar
 * las operaciones del sistema de gestión de recursos.
 */
public class SistemaGestor {

    /* Bloque de configuración inicial:
       aquí se definen los parámetros base del sistema */
    static final int MAX_CONEXIONES = 10; // límite de conexiones simultáneas

    static void mostrarConfig() {
        // Imprime la configuración actual del sistema
        System.out.println("Máximo de conexiones: " + MAX_CONEXIONES);
    }

    public static void main(String[] args) {
        mostrarConfig();
    }
}
