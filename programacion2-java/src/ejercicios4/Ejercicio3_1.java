package ejercicios4;

abstract class Documento {
    abstract void procesar(); // sin cuerpo
}

class Factura extends Documento {
    @Override
    public void procesar() {
        System.out.println("Procesando Factura...");
    }

    // Ejercicio 3.3: sobrecarga en clase hija
    public void procesar(boolean esUrgente) {
        if (esUrgente) {
            System.out.println("Procesando Factura URGENTE.");
        } else {
            procesar();
        }
    }
}

class Recibo extends Documento {
    @Override
    public void procesar() {
        System.out.println("Procesando Recibo...");
    }
}

public class Ejercicio3_1 {
    public static void main(String[] args) {
        // Ejercicio 3.2: polimorfismo — tipo de referencia es Documento
        Documento doc1 = new Factura();
        Documento doc2 = new Recibo();

        doc1.procesar(); // Java decide en tiempo de ejecución → Factura
        doc2.procesar(); // → Recibo

        // Ejercicio 3.3: sobrecarga en la clase hija
        Factura f = new Factura();
        f.procesar(true);
    }
}
