package ejercicios4;

class Reporte {
    public void generarEncabezado() {
        System.out.println("=== ENCABEZADO DEL REPORTE ===");
    }

    public String obtenerCuerpo() {
        return "Este es el cuerpo del reporte con los datos procesados.";
    }
}

public class Ejercicio2_1 {
    public static void main(String[] args) {
        Reporte r = new Reporte();
        r.generarEncabezado();
        String cuerpo = r.obtenerCuerpo();
        System.out.println(cuerpo);
    }
}