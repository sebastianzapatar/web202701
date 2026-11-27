package cap12_excepciones_records;

import java.util.List;

// Un 'record' en Java 26 declara una clase inmutable portadora de datos:
// genera automáticamente campos private final, constructor canónico,
// accesores (codigo(), nombre(), precio()), equals(), hashCode() y toString().
public class DemoRecordsJava26 {

    public record Producto(String codigo, String nombre, double precio) {
        // Constructor compacto: valida reglas antes de asignar los campos
        public Producto {
            if (codigo == null || codigo.isBlank()) {
                throw new IllegalArgumentException("El código es obligatorio.");
            }
            if (precio <= 0) {
                throw new IllegalArgumentException("El precio debe ser positivo.");
            }
            codigo = codigo.trim().toUpperCase();
        }

        // Un record puede tener métodos de instancia propios
        public double precioConIva(double tasaIva) {
            return precio * (1.0 + tasaIva);
        }
    }

    public static void main(String[] args) {
        var p1 = new Producto("  caf-01 ", "Café Especial", 25.00);
        var p2 = new Producto("CAF-01", "Café Especial", 25.00);

        System.out.println(p1); // toString() legible automático
        System.out.println("¿Son iguales por valor? " + p1.equals(p2)); // true
        System.out.printf("Con IVA (19%%): $%.2f%n", p1.precioConIva(0.19));

        List<Producto> catalogo = List.of(
            p1,
            new Producto("TEC-02", "Teclado Mecánico", 180.00)
        );
        catalogo.forEach(p -> System.out.printf("- %s: $%.2f%n", p.nombre(), p.precio()));
    }
}
