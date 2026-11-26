package cap10_polimorfismo;

/**
 * CAPÍTULO 10 · Superclase Abstracta Empleado que implementa PorPagar (Deitel Figs. 10.4 y 10.13)
 *
 * Al ser 'abstract', delega la implementación de obtenerMontoPago() a sus subclases concretas.
 */
public abstract class Empleado implements PorPagar {

    private final String primerNombre;
    private final String apellidoPaterno;
    private final String numeroSeguroSocial;

    public Empleado(String primerNombre, String apellidoPaterno, String numeroSeguroSocial) {
        this.primerNombre = primerNombre;
        this.apellidoPaterno = apellidoPaterno;
        this.numeroSeguroSocial = numeroSeguroSocial;
    }

    public String obtenerPrimerNombre()       { return primerNombre; }
    public String obtenerApellidoPaterno()    { return apellidoPaterno; }
    public String obtenerNumeroSeguroSocial() { return numeroSeguroSocial; }

    @Override
    public String toString() {
        return String.format("%s %s (NSS: %s)", primerNombre, apellidoPaterno, numeroSeguroSocial);
    }
}
