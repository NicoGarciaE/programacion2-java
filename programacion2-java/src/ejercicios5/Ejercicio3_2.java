package ejercicios5;

class ContadorBloque {
    int valor = 0;

    void incrementar() {
        // Código no crítico podría ir acá sin bloqueo

        synchronized (this) { // solo esta sección está protegida
            valor++;
        }

        // Más código no crítico podría ir acá
    }
}

public class Ejercicio3_2 {
    public static void main(String[] args) throws InterruptedException {
        ContadorBloque contador = new ContadorBloque();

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

        System.out.println("Resultado final (esperado 20000): " + contador.valor);
    }
}