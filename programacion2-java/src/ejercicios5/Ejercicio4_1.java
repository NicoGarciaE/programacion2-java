package ejercicios5;

class TareaPrioridad extends Thread {
    TareaPrioridad(String nombre) {
        setName(nombre);
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            Thread t = Thread.currentThread();
            System.out.println("Hilo: " + t.getName() +
                " | Prioridad: " + t.getPriority() +
                " | Valor: " + i);
        }
    }
}

public class Ejercicio4_1 {
    public static void main(String[] args) {
        TareaPrioridad baja  = new TareaPrioridad("Hilo-Baja");
        TareaPrioridad alta  = new TareaPrioridad("Hilo-Alta");

        baja.setPriority(1);   // mínima prioridad
        alta.setPriority(10);  // máxima prioridad

        baja.start();
        alta.start();
    }
}