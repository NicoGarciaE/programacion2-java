package ejercicios4;

class ReporteVarargs {
    public void agregarSecciones(String... secciones) {
        if (secciones.length == 0) {
            System.out.println("No se pasaron secciones.");
            return;
        }
        for (String seccion : secciones) {
            System.out.println("Sección: " + seccion);
        }
    }
}

public class Ejercicio2_3 {
    public static void main(String[] args) {
        ReporteVarargs r = new ReporteVarargs();
        r.agregarSecciones("Introducción", "Desarrollo", "Conclusión");
        System.out.println("---");
        r.agregarSecciones(); // sin argumentos
    }
}