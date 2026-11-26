package cap09_herencia;

/**
 * CAPÍTULO 9 · Superclase encapsulada EmpleadoPorComision (Deitel Fig. 9.12)
 *
 * Mantiene todos sus campos 'private' para preservar invariantes y validaciones
 * incluso frente a sus subclases.
 */
public class EmpleadoPorComision {

    private final String primerNombre;
    private final String apellidoPaterno;
    private final String numeroSeguroSocial;
    private double ventasBrutas;
    private double tarifaComision;

    public EmpleadoPorComision(String primerNombre, String apellidoPaterno,
                               String numeroSeguroSocial, double ventasBrutas,
                               double tarifaComision) {
        this.primerNombre = primerNombre;
        this.apellidoPaterno = apellidoPaterno;
        this.numeroSeguroSocial = numeroSeguroSocial;
        establecerVentasBrutas(ventasBrutas);
        establecerTarifaComision(tarifaComision);
    }

    public String obtenerPrimerNombre()       { return primerNombre; }
    public String obtenerApellidoPaterno()    { return apellidoPaterno; }
    public String obtenerNumeroSeguroSocial() { return numeroSeguroSocial; }

    public void establecerVentasBrutas(double ventas) {
        this.ventasBrutas = (ventas < 0.0) ? 0.0 : ventas;
    }
    public double obtenerVentasBrutas() { return ventasBrutas; }

    public void establecerTarifaComision(double tarifa) {
        this.tarifaComision = (tarifa > 0.0 && tarifa < 1.0) ? tarifa : 0.0;
    }
    public double obtenerTarifaComision() { return tarifaComision; }

    // Calcula ingresos reutilizando getters
    public double ingresos() {
        return obtenerTarifaComision() * obtenerVentasBrutas();
    }

    @Override
    public String toString() {
        return String.format("%s %s (NSS: %s) | Ventas: $%,.2f | Tarifa: %.2f",
                primerNombre, apellidoPaterno, numeroSeguroSocial,
                obtenerVentasBrutas(), obtenerTarifaComision());
    }
}
