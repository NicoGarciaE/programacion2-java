package ejercicios5;

class ContadorSincronizado {
    int valor = 0;

    synchronized void incrementar() { // ← ahora está protegido
        valor++;
    }
}

public class Ejercicio3_1 {
    public static void main(String[] args) throws InterruptedException {
        ContadorSincronizado contador = new ContadorSincronizado();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) contador.incrementar();
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) contador.incrementar();
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        // Ahora siempre será exactamente 20000
        System.out.println("Resultado final (esperado 20000): " + contador.valor);
    }
}