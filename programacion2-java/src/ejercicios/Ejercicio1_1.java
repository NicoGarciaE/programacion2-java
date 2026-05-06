package ejercicios;

public class Ejercicio1_1 {
    public static void main(String[] args) {

        // 1. Crear arreglo de 5 enteros
        int[] numeros = new int[5];

        // 2. Asignar valores a cada posición
        numeros[0] = 10;
        numeros[1] = 20;
        numeros[2] = 30;
        numeros[3] = 40;
        numeros[4] = 50;

        System.out.println("Arreglo original:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("  numeros[" + i + "] = " + numeros[i]);
        }

        // 3. Actualizar el tercer elemento (índice 2)
        numeros[2] = 99;
        System.out.println("\nDespués de actualizar el tercer elemento:");
        System.out.println("  numeros[2] = " + numeros[2]);

        // 4. Recuperar el último elemento usando length
        int ultimo = numeros[numeros.length - 1];
        System.out.println("\nÚltimo elemento (índice " + (numeros.length - 1) + "): " + ultimo);
    }
}