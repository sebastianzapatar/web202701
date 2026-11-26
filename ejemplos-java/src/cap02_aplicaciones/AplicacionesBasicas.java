package cap02_aplicaciones;

import java.util.Scanner;

/**
 * CAPÍTULO 2 · Aplicaciones en Java (Deitel Figs. 2.1, 2.6, 2.7 y 2.15)
 *
 * Reúne los conceptos clave del capítulo 2:
 *  1. Salida con print, println, printf y secuencias de escape
 *  2. Lectura de enteros desde teclado con Scanner
 *  3. Operadores aritméticos (+, -, *, /, %) y división entera
 *  4. Toma de decisiones con operadores relacionales y de igualdad
 */
public class AplicacionesBasicas {

    public static void main(String[] args) {
        // 1. SALIDA FORMATEADA (print, println, printf)
        System.out.print("Bienvenido a ");       // sin salto de línea
        System.out.println("Java 26 con Deitel!"); // agrega salto de línea

        // Secuencias de escape: \n (nueva línea), \t (tabulación), \" (comilla doble)
        System.out.println("\t\"Aprender comentando cada línea acelera el dominio.\"\n");

        // 2. LECTURA DE DATOS CON SCANNER (try-with-resources cierra Scanner automáticamente)
        try (Scanner entrada = new Scanner(System.in)) {
            System.out.print("Escribe el primer entero: ");
            int numero1 = entrada.nextInt(); // lee un entero desde System.in

            System.out.print("Escribe el segundo entero: ");
            int numero2 = entrada.nextInt();

            // 3. ARITMÉTICA BÁSICA Y PRECEDENCIA
            int suma = numero1 + numero2;
            int resta = numero1 - numero2;
            int producto = numero1 * numero2;

            System.out.printf("Suma: %d | Resta: %d | Producto: %d%n", suma, resta, producto);

            // Protegemos contra división por cero antes de usar / y %
            if (numero2 != 0) {
                int cocienteEntero = numero1 / numero2; // trunca los decimales
                int residuo = numero1 % numero2;        // resto de la división
                double cocienteReal = (double) numero1 / numero2; // cast para decimales

                System.out.printf("División entera: %d (residuo: %d) | División real: %.2f%n",
                        cocienteEntero, residuo, cocienteReal);
            } else {
                System.out.println("No se puede dividir entre 0.");
            }

            // 4. OPERADORES DE IGUALDAD Y RELACIONALES (Fig. 2.15)
            if (numero1 == numero2) System.out.printf("%d == %d%n", numero1, numero2);
            if (numero1 != numero2) System.out.printf("%d != %d%n", numero1, numero2);
            if (numero1 < numero2)  System.out.printf("%d < %d%n", numero1, numero2);
            if (numero1 > numero2)  System.out.printf("%d > %d%n", numero1, numero2);
            if (numero1 <= numero2) System.out.printf("%d <= %d%n", numero1, numero2);
            if (numero1 >= numero2) System.out.printf("%d >= %d%n", numero1, numero2);
        }
    }
}
