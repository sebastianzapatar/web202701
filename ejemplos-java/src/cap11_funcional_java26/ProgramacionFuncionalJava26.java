package cap11_funcional_java26;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Gatherers;

/**
 * MÓDULO 11 · Programación Funcional en Java 26
 *
 * Demuestra:
 *  1. Expresiones Lambda y Referencias a Métodos (::)
 *  2. Interfaces Funcionales (Predicate, Function, Consumer, Supplier, @FunctionalInterface)
 *  3. Streams API (filter, map, sorted, reduce, groupingBy, toList)
 *  4. Optional<T> para evitar NullPointerException
 *  5. Java 26 moderno: record, sealed interface + Pattern Matching en switch, y Stream Gatherers
 */
public class ProgramacionFuncionalJava26 {

    // Interfaz funcional propia (exactamente 1 método abstracto)
    @FunctionalInterface
    interface OperacionFinanciera {
        double aplicar(double monto);
    }

    // Java 16–26: 'record' genera automáticamente campos private final, constructor,
    // métodos de acceso (nombre(), salario()... no getNombre()), equals, hashCode y toString
    // Es inmutable por diseño — ideal para programación funcional.
    public record EmpleadoRecord(String nombre, String departamento, double salario) {}

    // Java 17–26: 'sealed interface' restringe EXACTAMENTE qué tipos pueden implementarla.
    // Esto permite que 'switch' sea exhaustivo sin necesitar 'default'.
    public sealed interface Pago permits PagoFactura, PagoNomina {}
    public record PagoFactura(String codigo, int cantidad, double precioUnitario) implements Pago {}
    public record PagoNomina(String empleado, double salarioBase, double bono) implements Pago {}

    public static void main(String[] args) {
        // 1. INTERFACES FUNCIONALES Y LAMBDAS
        Predicate<EmpleadoRecord> ganaBien = e -> e.salario() >= 2500.0;
        Function<EmpleadoRecord, String> aEtiqueta = e -> e.nombre().toUpperCase() + " (" + e.departamento() + ")";
        Consumer<String> imprimir = System.out::println; // referencia a método (::)
        Supplier<Double> tasaBono = () -> 1.10;          // proveedor sin parámetros

        // Uso de nuestra propia @FunctionalInterface con lambda
        OperacionFinanciera aplicarBono = monto -> monto * tasaBono.get();

        // List.of crea una lista INMUTABLE (estilo funcional)
        List<EmpleadoRecord> equipo = List.of(
            new EmpleadoRecord("Ana Gómez", "Ingeniería", 3200.0),
            new EmpleadoRecord("Luis Pérez", "Soporte", 1900.0),
            new EmpleadoRecord("Sofía Mora", "Ingeniería", 4100.0),
            new EmpleadoRecord("Carlos Ruiz", "Datos", 2800.0),
            new EmpleadoRecord("Mateo Gil", "Datos", 2300.0),
            new EmpleadoRecord("Laura Díaz", "Producto", 3500.0)
        );

        // 2. PIPELINE DE STREAMS: filter -> map -> sorted -> toList()
        System.out.println("=== Empleados con salario >= $2,500 ordenados alfabéticamente ===");
        equipo.stream()
              .filter(ganaBien)                       // conserva solo quienes cumplen el Predicate
              .sorted(Comparator.comparing(EmpleadoRecord::nombre))
              .map(aEtiqueta)                         // transforma EmpleadoRecord -> String
              .forEach(imprimir);                     // operación terminal Consumer

        // 3. REDUCE Y AGRUPACIÓN CON COLLECTORS
        double nominaConBono = equipo.stream()
                .mapToDouble(e -> aplicarBono.aplicar(e.salario()))
                .sum();
        System.out.printf("%nNómina total con bono del 10%%: $%,.2f%n", nominaConBono);

        Map<String, Double> promedioPorDepto = equipo.stream()
                .collect(Collectors.groupingBy(
                        EmpleadoRecord::departamento,
                        Collectors.averagingDouble(EmpleadoRecord::salario)
                ));
        System.out.println("Promedio por departamento: " + promedioPorDepto);

        // 4. OPTIONAL<T>: búsqueda segura sin NullPointerException
        Optional<EmpleadoRecord> mejorPagado = equipo.stream()
                .max(Comparator.comparingDouble(EmpleadoRecord::salario));

        String resumenTop = mejorPagado
                .map(e -> e.nombre() + " ($" + e.salario() + ")")
                .orElse("Sin empleados registrados");
        System.out.println("Mejor pagado (Optional): " + resumenTop);

        // 5. SEALED INTERFACE + PATTERN MATCHING EN SWITCH (exhaustivo en Java 21–26)
        List<Pago> pagos = List.of(
            new PagoFactura("F-101", 3, 120.0),
            new PagoNomina("Ana Gómez", 3200.0, 350.0)
        );
        System.out.println("\n=== Pattern Matching con Sealed + Record (Java 26) ===");
        for (Pago p : pagos) {
            // Desestructuración directa de records en switch (Record Patterns)
            String linea = switch (p) {
                case PagoFactura(var cod, var cant, var precio) ->
                        String.format("Factura %s -> Total $%,.2f", cod, cant * precio);
                case PagoNomina(var emp, var base, var bono) ->
                        String.format("Nómina %s -> Total $%,.2f", emp, base + bono);
            };
            System.out.println("  " + linea);
        }

        // 6. STREAM GATHERERS (Estabilizado en Java 24 / disponible en Java 26)
        // Agrupa el stream en ventanas fijas de 2 elementos sin escribir bucles manuales
        List<List<String>> lotes = equipo.stream()
                .map(EmpleadoRecord::nombre)
                .gather(Gatherers.windowFixed(2))
                .toList();
        System.out.println("\nLotes con Gatherers.windowFixed(2): " + lotes);
    }
}
