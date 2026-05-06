package ejercicios5;

public class Ejercicio4_2 {
    public static void main(String[] args) {

        Thread hiloLargo = new Thread(() -> {
            try {
                System.out.println("Hilo secundario: iniciando tarea larga...");
                Thread.sleep(5000); // simula tarea de 5 segundos
                System.out.println("Hilo secundario: tarea completada.");
            } catch (InterruptedException e) {
                // Se llega acá si alguien llamó interrupt() mientras dormía
                System.out.println("Hilo secundario: ¡fui interrumpido!");
            }
        });

        hiloLargo.start();

        // --- Opción A: esperar con join() ---
        // try {
        //     System.out.println("Main: esperando al hilo secundario...");
        //     hiloLargo.join();
        //     System.out.println("Main: el hilo secundario terminó.");
        // } catch (InterruptedException e) {
        //     e.printStackTrace();
        // }

        // --- Opción B: interrumpir ---
        try {
            Thread.sleep(1000); // el main espera 1 segundo
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Main: interrumpiendo al hilo secundario...");
        hiloLargo.interrupt(); // envía la señal de interrupción
    }
}