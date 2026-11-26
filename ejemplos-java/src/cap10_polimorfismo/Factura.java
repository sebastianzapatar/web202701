package cap10_polimorfismo;

/**
 * CAPÍTULO 10 · Clase Factura que implementa PorPagar (Deitel Fig. 10.12)
 */
public class Factura implements PorPagar {

    private final String numeroPieza;
    private final String descripcionPieza;
    private final int cantidad;
    private final double precioPorArticulo;

    public Factura(String numeroPieza, String descripcionPieza,
                   int cantidad, double precioPorArticulo) {
        this.numeroPieza = numeroPieza;
        this.descripcionPieza = descripcionPieza;
        this.cantidad = Math.max(cantidad, 0);
        this.precioPorArticulo = Math.max(precioPorArticulo, 0.0);
    }

    @Override
    public double obtenerMontoPago() {
        return cantidad * precioPorArticulo;
    }

    @Override
    public String toString() {
        return String.format("Factura #%s (%s) | %d uds × $%,.2f",
                numeroPieza, descripcionPieza, cantidad, precioPorArticulo);
    }
}
