package cap09_herencia;

/**
 * CAPÍTULO 9 · Subclase EmpleadoBaseMasComision (Deitel Fig. 9.13)
 *
 * Relación "es un": un EmpleadoBaseMasComision ES UN EmpleadoPorComision con salario base adicional.
 */
public class EmpleadoBaseMasComision extends EmpleadoPorComision {

    private double salarioBase; // único campo adicional en la subclase

    public EmpleadoBaseMasComision(String nombre, String apellido, String nss,
                                   double ventas, double tarifa, double salarioBase) {
        // super(...) invoca al constructor de la superclase y DEBE ir antes que cualquier uso de 'this'
        super(nombre, apellido, nss, ventas, tarifa);
        establecerSalarioBase(salarioBase);
    }

    public void establecerSalarioBase(double salario) {
        this.salarioBase = (salario < 0.0) ? 0.0 : salario;
    }

    public double obtenerSalarioBase() {
        return salarioBase;
    }

    // Sobrescritura (@Override): reutiliza super.ingresos() para evitar recursión infinita
    @Override
    public double ingresos() {
        return obtenerSalarioBase() + super.ingresos();
    }

    @Override
    public String toString() {
        return String.format("Con salario base | %s | Base: $%,.2f",
                super.toString(), obtenerSalarioBase());
    }

    public static void main(String[] args) {
        EmpleadoBaseMasComision bob = new EmpleadoBaseMasComision(
                "Bob", "Lewis", "444-44-4444", 5000.0, 0.04, 300.0);

        System.out.println(bob);
        System.out.printf("Ingresos totales: $%,.2f%n", bob.ingresos());
    }
}
