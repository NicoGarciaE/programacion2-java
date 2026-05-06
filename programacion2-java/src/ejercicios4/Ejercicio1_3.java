package ejercicios4;

class CuentaBancariaE {
    private double saldo;
    private String numeroCuenta;

    CuentaBancariaE(String numeroCuenta, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
    }

    public void depositar(double monto) {
        if (monto <= 0) {
            System.out.println("Error: el monto debe ser positivo.");
            return;
        }
        saldo += monto;
        System.out.println("Depósito de $" + monto + " exitoso.");
    }

    public double getSaldo() {
        return saldo;
    }

    // Agregamos un getter para usar numeroCuenta y eliminar el warning
    public String getNumeroCuenta() {
        return numeroCuenta;
    }
}

public class Ejercicio1_3 {
    public static void main(String[] args) {
        CuentaBancariaE cuenta = new CuentaBancariaE("001-123", 500); // ← sin nombre de parámetros
        cuenta.depositar(200);
        cuenta.depositar(-50);
        System.out.println("Número de cuenta: " + cuenta.getNumeroCuenta());
        System.out.println("Saldo actual: $" + cuenta.getSaldo());
    }
}