package cap10_polimorfismo;

/**
 * CAPÍTULO 10 · Sistema de Nómina Polimórfico completo con PorPagar[],
 * subclases concretas, Pattern Matching en instanceof (Java 16–26) y enlace dinámico.
 * Basado en Deitel Figs. 10.5–10.9 y 10.14–10.15.
 */
public class SistemaNominaPolimorfico {

    static class EmpleadoAsalariado extends Empleado {
        private final double salarioSemanal;

        public EmpleadoAsalariado(String n, String a, String nss, double salarioSemanal) {
            super(n, a, nss);
            this.salarioSemanal = Math.max(salarioSemanal, 0.0);
        }

        @Override
        public double obtenerMontoPago() {
            return salarioSemanal;
        }

        @Override
        public String toString() {
            return "Empleado asalariado: " + super.toString();
        }
    }

    static class EmpleadoPorHoras extends Empleado {
        private final double sueldoHora;
        private final double horas;

        public EmpleadoPorHoras(String n, String a, String nss, double sueldoHora, double horas) {
            super(n, a, nss);
            this.sueldoHora = Math.max(sueldoHora, 0.0);
            this.horas = (horas >= 0.0 && horas <= 168.0) ? horas : 0.0;
        }

        @Override
        public double obtenerMontoPago() {
            return (horas <= 40)
                    ? sueldoHora * horas
                    : 40 * sueldoHora + (horas - 40) * sueldoHora * 1.5;
        }

        @Override
        public String toString() {
            return String.format("Empleado por horas: %s (%.1f h)", super.toString(), horas);
        }
    }

    static class EmpleadoPorComisionPoly extends Empleado {
        private final double ventasBrutas;
        private final double tarifaComision;

        public EmpleadoPorComisionPoly(String n, String a, String nss, double ventas, double tarifa) {
            super(n, a, nss);
            this.ventasBrutas = Math.max(ventas, 0.0);
            this.tarifaComision = (tarifa > 0.0 && tarifa < 1.0) ? tarifa : 0.0;
        }

        @Override
        public double obtenerMontoPago() {
            return ventasBrutas * tarifaComision;
        }

        @Override
        public String toString() {
            return "Empleado por comisión: " + super.toString();
        }
    }

    static class EmpleadoBaseMasComisionPoly extends EmpleadoPorComisionPoly {
        private double salarioBase;

        public EmpleadoBaseMasComisionPoly(String n, String a, String nss,
                                           double ventas, double tarifa, double salarioBase) {
            super(n, a, nss, ventas, tarifa);
            this.salarioBase = Math.max(salarioBase, 0.0);
        }

        public double obtenerSalarioBase() { return salarioBase; }
        public void establecerSalarioBase(double base) { this.salarioBase = Math.max(base, 0.0); }

        @Override
        public double obtenerMontoPago() {
            return salarioBase + super.obtenerMontoPago();
        }

        @Override
        public String toString() {
            return "Empleado base + comisión: " + super.toString();
        }
    }

    public static void main(String[] args) {
        // Arreglo polimórfico heterogéneo: mezcla Facturas y distintos tipos de Empleado
        PorPagar[] objetosPorPagar = {
            new Factura("01234", "Asiento ergonómico", 2, 375.00),
            new EmpleadoAsalariado("Ana", "Gómez", "111-11", 800.00),
            new EmpleadoPorHoras("Karen", "Price", "222-22", 16.75, 45.0),
            new EmpleadoPorComisionPoly("Sue", "Jones", "333-33", 10000.0, 0.06),
            new EmpleadoBaseMasComisionPoly("Bob", "Lewis", "444-44", 5000.0, 0.04, 300.0)
        };

        double granTotal = 0.0;

        System.out.println("=== Procesamiento Polimórfico (PorPagar[]) ===\n");
        for (PorPagar actual : objetosPorPagar) {
            System.out.println(actual);

            // Pattern Matching para instanceof (Java 16–26): evita el cast manual redundante
            if (actual instanceof EmpleadoBaseMasComisionPoly empBase) {
                empBase.establecerSalarioBase(empBase.obtenerSalarioBase() * 1.10);
                System.out.printf("  -> Bono +10%% aplicado. Nuevo salario base: $%,.2f%n",
                        empBase.obtenerSalarioBase());
            }

            // Enlace dinámico: la JVM ejecuta la versión real de obtenerMontoPago()
            double monto = actual.obtenerMontoPago();
            granTotal += monto;
            System.out.printf("  -> Pago a realizar: $%,.2f%n%n", monto);
        }

        System.out.printf("TOTAL GENERAL A PAGAR: $%,.2f%n", granTotal);
    }
}
