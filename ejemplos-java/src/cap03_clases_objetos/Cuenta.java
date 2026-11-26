package cap03_clases_objetos;

/**
 * CAPÍTULO 3 · Clase Cuenta con validación y tipo double (Deitel Fig. 3.13)
 *
 * Representa una cuenta bancaria simple cuyo saldo nunca puede volverse negativo.
 */
public class Cuenta {

    private String titular; // nombre del dueño de la cuenta
    private double saldo;   // número decimal de doble precisión (64 bits)

    // Constructor con validación inicial
    public Cuenta(String titular, double saldoInicial) {
        this.titular = titular;
        // Solo aceptamos saldos mayores que 0.0; de lo contrario conserva el valor por defecto (0.0)
        if (saldoInicial > 0.0) {
            this.saldo = saldoInicial;
        }
    }

    // Abona (deposita) un monto positivo al saldo actual
    public void abonar(double monto) {
        if (monto > 0.0) {
            saldo += monto; // equivalente a: saldo = saldo + monto
        }
    }

    // Retira dinero solo si el monto es positivo y hay fondos suficientes
    public boolean retirar(double monto) {
        if (monto > 0.0 && monto <= saldo) {
            saldo -= monto;
            return true;
        }
        return false; // operación rechazada sin corromper el saldo
    }

    public String obtenerTitular() {
        return titular;
    }

    public double obtenerSaldo() {
        return saldo;
    }
}
