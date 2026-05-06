package ejercicios3;

class ProductoInvalidoException extends RuntimeException {
    ProductoInvalidoException(String mensaje) {
        super(mensaje);
    }
}

class Producto {
    private double precio;
    private String nombre;

    Producto(String nombre, double precio) {
        if (precio <= 0) {
            throw new ProductoInvalidoException(
                "El precio debe ser mayor a cero. Recibido: " + precio
            );
        }
        this.nombre = nombre;
        this.precio = precio;
    }

    @Override
    public String toString() {
        return nombre + " ($" + precio + ")";
    }
}

public class Ejercicio3_2 {
    public static void main(String[] args) {

        // Con try/catch para observar el comportamiento
        try {
            new Producto("Silla", -50); // sin asignar a variable
        } catch (ProductoInvalidoException e) {
            System.out.println("Error al crear producto: " + e.getMessage());
        }

        Producto p2 = new Producto("Mesa", 200); // ← sin "precio:"
        System.out.println("Producto creado: " + p2);
    }
}