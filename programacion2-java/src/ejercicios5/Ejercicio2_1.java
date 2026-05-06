package ejercicios5;

class Contador {
    int valor = 0;

    void incrementar() {
        valor++; // ← sección crítica SIN protección
    }
}

public class Ejercicio2_1 {
    public static void main(String[] args) throws InterruptedException {
        Contador contador = new Contador();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) contador.incrementar();
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) contador.incrementar();
        });

        t1.start();
        t2.start();

        // join() espera a que ambos terminen antes de imprimir
        t1.join();
        t2.join();

        // Debería ser 20000, pero será un número menor e impredecible
        System.out.println("Resultado final (esperado 20000): " + contador.valor);
    }
}