package ejercicios5;

class TareaRunnable implements Runnable {
    private String nombre;

    TareaRunnable(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(nombre + " → " + i);
        }
    }
}

public class Ejercicio1_2 {
    public static void main(String[] args) {
        TareaRunnable tarea = new TareaRunnable("Runnable");

        // El Runnable se pasa como argumento al constructor de Thread
        Thread t1 = new Thread(tarea);
        Thread t2 = new Thread(tarea);

        t1.start();
        t2.start();
    }
}