package ejercicios5;

class TareaHilo extends Thread {
    private String nombre;

    TareaHilo(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(nombre + " → " + i);
        }
    }
}

public class Ejercicio1_1 {
    public static void main(String[] args) {
        TareaHilo h1 = new TareaHilo("Hilo-A");
        TareaHilo h2 = new TareaHilo("Hilo-B");
        TareaHilo h3 = new TareaHilo("Hilo-C");

        h1.start(); // la JVM decide cuándo ejecuta cada uno
        h2.start();
        h3.start();
    }
}