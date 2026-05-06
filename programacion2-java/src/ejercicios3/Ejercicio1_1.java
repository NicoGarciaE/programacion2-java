package ejercicios3;

public class Ejercicio1_1 {
    public static void main(String[] args) {
        try {
            Integer.parseInt("abc"); // lanza NumberFormatException
        } catch (NumberFormatException e) {
            System.out.println("Mensaje: " + e.getMessage());
            System.out.println("Tipo: " + e.getClass().getName());
        }
    }
}