package cap05_control_parte2;

/**
 * CAPÍTULO 5 · Instrucciones de Control: Parte 2 (Deitel Figs. 5.6, 5.7, 5.9, 5.12, 5.13 y 5.18)
 *
 * Incluye tanto el estilo clásico de Deitel como la expresión switch moderna de Java 14–26 (->).
 */
public class ControlParte2 {

    public static void main(String[] args) {
        // 1. INTERÉS COMPUESTO CON BUCLE FOR (Fig. 5.6): a = p (1 + r)^n
        System.out.println("=== Interés Compuesto (5% anual por 10 años) ===");
        double principal = 1000.0;
        double tasa = 0.05;
        System.out.printf("%s%20s%n", "Año", "Monto en depósito");
        for (int anio = 1; anio <= 10; anio++) {
            double monto = principal * Math.pow(1.0 + tasa, anio);
            System.out.printf("%4d%,20.2f%n", anio, monto);
        }

        // 2. BUCLE DO...WHILE (Fig. 5.7): se ejecuta AL MENOS una vez
        System.out.print("\n=== do...while del 1 al 5 ===\n");
        int contador = 1;
        do {
            System.out.printf("%d ", contador);
            ++contador;
        } while (contador <= 5);
        System.out.println();

        // 3. EXPRESIÓN SWITCH MODERNA CON FLECHA (->) (Java 14–26)
        // Ventajas: NO necesita 'break', evita fall-through accidental y devuelve valor directo.
        System.out.println("\n=== Expresión switch moderna con -> y yield (Java 26) ===");
        int[] notas = { 95, 82, 74, 100, 61, 45 };
        for (int nota : notas) {
            String letra = switch (nota / 10) {
                case 9, 10 -> "A (Excelente)";     // múltiples etiquetas separadas por coma
                case 8     -> "B (Sobresaliente)";
                case 7     -> "C (Bueno)";
                case 6     -> {                    // bloque de varias líneas usa 'yield'
                    System.out.print("  [Aviso: aprobado con nota mínima] ");
                    yield "D (Suficiente)";
                }
                default    -> "F (Reprobado)";     // obligatorio cuando switch devuelve valor
            }; // punto y coma obligatorio al cerrar una expresión switch asignada a variable
            System.out.printf("Nota %3d -> %s%n", nota, letra);
        }

        // 3B. SWITCH CON PATTERN MATCHING, NULL Y GUARDAS 'when' (Java 21–26)
        System.out.println("\n=== switch con case null y guardas when (Java 26) ===");
        Object[] entradas = { null, "   ", "Java 26", 42, -5 };
        for (Object dato : entradas) {
            String descripcion = switch (dato) {
                case null                      -> "Valor nulo manejado de forma segura (sin NPE)";
                case String s when s.isBlank() -> "Cadena vacía o solo espacios";
                case String s                  -> "Texto válido: " + s.toUpperCase();
                case Integer n when n > 0      -> "Entero positivo: " + n;
                case Integer n                 -> "Entero cero o negativo: " + n;
                default                        -> "Otro tipo: " + dato;
            };
            System.out.println("  " + descripcion);
        }

        // 4. BREAK VS CONTINUE (Figs. 5.12 y 5.13)
        System.out.print("\nbreak al llegar a 5   : ");
        for (int i = 1; i <= 10; i++) {
            if (i == 5) break; // aborta el bucle por completo
            System.out.print(i + " ");
        }

        System.out.print("\ncontinue al llegar a 5: ");
        for (int i = 1; i <= 10; i++) {
            if (i == 5) continue; // salta solo esta iteración
            System.out.print(i + " ");
        }

        // 5. OPERADORES LÓGICOS EN CORTOCIRCUITO (&& y ||)
        int divisor = 0;
        int total = 100;
        // Como divisor != 0 es false, Java NO evalúa (total / divisor) y evita ArithmeticException
        boolean condicionSegura = (divisor != 0) && (total / divisor > 5);
        System.out.printf("%n%nEvaluación en cortocircuito segura: %b%n", condicionSegura);
    }
}
