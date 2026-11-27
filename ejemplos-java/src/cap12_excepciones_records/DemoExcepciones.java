package cap12_excepciones_records;

import java.util.InputMismatchException;
import java.util.Scanner;

// Demostración de try / catch / finally, multi-catch, try-with-resources
// y lanzamiento de excepciones personalizadas en Java 26.
public class DemoExcepciones {

    public static double retirar(double saldo, double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor que 0.");
        }
        if (monto > saldo) {
            throw new SaldoInsuficienteException(saldo, monto);
        }
        return saldo - monto;
    }

    public static void main(String[] args) {
        double saldo = 500.00;

        // try-with-resources cierra el Scanner automáticamente al salir del bloque
        try (Scanner entrada = new Scanner(System.in)) {
            System.out.printf("Saldo disponible: $%.2f%n", saldo);
            System.out.print("¿Cuánto deseas retirar? ");
            double monto = entrada.nextDouble();

            saldo = retirar(saldo, monto);
            System.out.printf("Retiro exitoso. Nuevo saldo: $%.2f%n", saldo);
        } catch (InputMismatchException e) {
            System.err.println("Error de entrada: debes escribir un número válido.");
        } catch (IllegalArgumentException | SaldoInsuficienteException e) {
            // Multi-catch (Java 7+): maneja varias excepciones con la misma lógica
            System.err.println("Operación rechazada: " + e.getMessage());
        } finally {
            // Se ejecuta SIEMPRE, haya ocurrido excepción o no
            System.out.println("Sesión de cajero finalizada.");
        }
    }
}
