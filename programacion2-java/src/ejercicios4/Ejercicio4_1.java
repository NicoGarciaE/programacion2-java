package ejercicios4;

interface Exportable {
    void exportar();
}

interface Auditable {
    void registrarAuditoria();
}

class FacturaCompleta extends Documento implements Exportable, Auditable {
    @Override
    public void procesar() {
        System.out.println("Factura completa procesada.");
    }

    @Override
    public void exportar() {
        System.out.println("Factura exportada a PDF.");
    }

    @Override
    public void registrarAuditoria() {
        System.out.println("Auditoría registrada para la factura.");
    }
}

public class Ejercicio4_1 {

    // Ejercicio 4.2: el método solo conoce la interfaz, no la clase concreta
    static void enviarAImpresion(Exportable doc) {
        System.out.println("Enviando a impresión...");
        doc.exportar();
    }

    public static void main(String[] args) {
        FacturaCompleta factura = new FacturaCompleta();
        factura.procesar();
        factura.registrarAuditoria();

        // Polimorfismo de interfaz
        enviarAImpresion(factura);
    }
}
