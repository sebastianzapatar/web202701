package cap03_clases_objetos;

/**
 * CAPÍTULO 3 · Clase controladora (Driver) para probar LibroCalificaciones y Cuenta
 */
public class PruebaCap03 {

    public static void main(String[] args) {
        // Instanciación de dos objetos independientes en el Heap con 'new'
        LibroCalificaciones libro1 = new LibroCalificaciones("CS101 Introducción a Java 26");
        LibroCalificaciones libro2 = new LibroCalificaciones("CS102 Estructuras de Datos");

        libro1.mostrarMensaje();
        libro2.mostrarMensaje();

        // Probamos la clase Cuenta con saldo válido y saldo inicial inválido (-7.53)
        Cuenta cuenta1 = new Cuenta("Ana Gómez", 50.00);
        Cuenta cuenta2 = new Cuenta("Carlos Ruiz", -7.53); // quedará en 0.00 por validación

        System.out.printf("%nSaldo inicial de %s: $%.2f%n", cuenta1.obtenerTitular(), cuenta1.obtenerSaldo());
        System.out.printf("Saldo inicial de %s: $%.2f%n", cuenta2.obtenerTitular(), cuenta2.obtenerSaldo());

        // Abonamos y retiramos de forma segura
        cuenta1.abonar(25.50);
        boolean retiroOk = cuenta1.retirar(30.00);

        System.out.printf("¿Retiro exitoso? %b | Nuevo saldo de %s: $%.2f%n",
                retiroOk, cuenta1.obtenerTitular(), cuenta1.obtenerSaldo());
    }
}
