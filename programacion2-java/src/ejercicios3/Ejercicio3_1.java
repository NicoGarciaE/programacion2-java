package ejercicios3;

// Excepción personalizada checked
class SaldoInsuficienteException extends Exception {
    SaldoInsuficienteException(String mensaje) {
        super(mensaje);
    }
}

class CuentaBancaria {
    private double saldo;

    CuentaBancaria(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    // throws obliga al llamador a manejar la excepción
    void retirar(double monto) throws SaldoInsuficienteException {
        if (monto > saldo) {
            throw new SaldoInsuficienteException(
                "Saldo insuficiente. Saldo actual: " + saldo + ", monto pedido: " + monto
            );
        }
        saldo -= monto;
        System.out.println("Retiro exitoso. Saldo restante: " + saldo);
    }
}

public class Ejercicio3_1 {
    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria(1000);

        try {
            cuenta.retirar(500);  // ok
            cuenta.retirar(800);  // falla: saldo insuficiente
        } catch (SaldoInsuficienteException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}