package cap04_control_parte1;

import java.util.Scanner;

/**
 * CAPÍTULO 4 · Instrucciones de Control: Parte 1 (Deitel Figs. 4.9, 4.12 y 4.16)
 *
 * Demuestra:
 *  1. Escalera if...else if...else y operador ternario (?:)
 *  2. Repetición while controlada por centinela (-1) con cast explícito (double)
 *  3. Preincremento (++c) vs. postincremento (c++)
 */
public class ControlParte1 {

    public static void main(String[] args) {
        // 1. DEMOSTRACIÓN DE PREINCREMENTO VS. POSTINCREMENTO (Fig. 4.16)
        int c = 5;
        System.out.println("=== Preincremento vs Postincremento ===");
        System.out.println("Inicial c       : " + c);   // 5
        System.out.println("Postincremento c++: " + c++); // usa 5, luego c pasa a 6
        System.out.println("Después de c++  : " + c);   // 6

        c = 5;
        System.out.println("Preincremento ++c : " + ++c); // primero suma a 6, luego usa 6
        System.out.println("Después de ++c  : " + c);   // 6

        // 2. PROMEDIO CONTROLADO POR CENTINELA (-1) (Fig. 4.9)
        System.out.println("\n=== Promedio de calificaciones (centinela -1) ===");
        try (Scanner entrada = new Scanner(System.in)) {
            int total = 0;       // acumulador de notas
            int contador = 0;    // cuántas notas válidas se ingresaron
            int aprobados = 0;   // contador anidado para análisis

            // Lectura inicial antes del while (priming read)
            System.out.print("Escribe una calificación (0-100) o -1 para terminar: ");
            int nota = entrada.nextInt();

            while (nota != -1) {
                total += nota; // operador de asignación compuesto
                contador++;

                // Selección anidada con operador ternario para clasificar la nota
                String letra = clasificarLetra(nota);
                String estado = (nota >= 60 ? "Aprobado" : "Reprobado");
                if (nota >= 60) {
                    aprobados++;
                }
                System.out.printf("  -> Nota %d = Letra %s (%s)%n", nota, letra, estado);

                // Nueva lectura al final del bucle para poder avanzar hacia el centinela
                System.out.print("Escribe otra calificación o -1 para terminar: ");
                nota = entrada.nextInt();
            }

            // Fase de terminación: evitar división por cero si el usuario escribió -1 al inicio
            if (contador > 0) {
                // Cast explícito (double) para obtener división real y no truncada
                double promedio = (double) total / contador;
                System.out.printf("%nTotal de %d notas = %d | Promedio = %.2f | Aprobados = %d%n",
                        contador, total, promedio, aprobados);
            } else {
                System.out.println("No se introdujeron calificaciones.");
            }
        }
    }

    // Método auxiliar con escalera if...else if...else
    private static String clasificarLetra(int nota) {
        if (nota >= 90)      return "A";
        else if (nota >= 80) return "B";
        else if (nota >= 70) return "C";
        else if (nota >= 60) return "D";
        else                 return "F";
    }
}
