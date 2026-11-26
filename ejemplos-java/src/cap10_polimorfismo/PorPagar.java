package cap10_polimorfismo;

/**
 * CAPÍTULO 10 · Interfaz PorPagar (Deitel Fig. 10.11)
 *
 * Define un contrato polimórfico común para clases NO relacionadas por herencia
 * (Factura y toda la jerarquía de Empleado).
 */
public interface PorPagar {
    // Todos los métodos de una interfaz sin cuerpo son implícitamente public abstract
    double obtenerMontoPago();
}
