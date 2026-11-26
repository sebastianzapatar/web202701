package cap08_clases_avanzadas;

import java.util.EnumSet;
import static java.lang.Math.PI;
import static java.lang.Math.sqrt;

/**
 * CAPÍTULO 8 · Tiempo2 (this y constructores sobrecargados), Composición (Fecha/Empleado),
 * Enumeraciones avanzadas (Libro), miembros static y constantes final.
 * Basado en Deitel Figs. 8.5, 8.7, 8.8, 8.10, 8.12 y 8.15.
 */
public class ClasesAvanzadas {

    // --- 1. TIEMPO2 CON CONSTRUCTORES SOBRECARGADOS Y THIS(...) ---
    static class Tiempo2 {
        private int hora, minuto, segundo;

        public Tiempo2() { this(0, 0, 0); }
        public Tiempo2(int h) { this(h, 0, 0); }
        public Tiempo2(int h, int m) { this(h, m, 0); }
        public Tiempo2(Tiempo2 otro) { this(otro.hora, otro.minuto, otro.segundo); }

        public Tiempo2(int h, int m, int s) {
            establecerTiempo(h, m, s);
        }

        public void establecerTiempo(int hora, int minuto, int segundo) {
            this.hora    = (hora    >= 0 && hora    < 24) ? hora    : 0;
            this.minuto  = (minuto  >= 0 && minuto  < 60) ? minuto  : 0;
            this.segundo = (segundo >= 0 && segundo < 60) ? segundo : 0;
        }

        public String aStringUniversal() {
            return String.format("%02d:%02d:%02d", hora, minuto, segundo);
        }

        @Override
        public String toString() {
            return String.format("%d:%02d:%02d %s",
                    ((hora == 0 || hora == 12) ? 12 : hora % 12),
                    minuto, segundo, (hora < 12 ? "AM" : "PM"));
        }
    }

    // --- 2. COMPOSICIÓN ("TIENE UN"): FECHA + EMPLEADO ---
    static class Fecha {
        private final int mes, dia, anio;

        public Fecha(int mes, int dia, int anio) {
            this.mes = (mes > 0 && mes <= 12) ? mes : 1;
            this.anio = anio;
            this.dia = comprobarDia(dia);
        }

        private int comprobarDia(int diaPrueba) {
            int[] diasPorMes = { 0,31,28,31,30,31,30,31,31,30,31,30,31 };
            if (diaPrueba > 0 && diaPrueba <= diasPorMes[mes]) return diaPrueba;
            if (mes == 2 && diaPrueba == 29 &&
               (anio % 400 == 0 || (anio % 4 == 0 && anio % 100 != 0))) {
                return diaPrueba;
            }
            return 1;
        }

        @Override
        public String toString() {
            return String.format("%02d/%02d/%d", dia, mes, anio);
        }
    }

    static class EmpleadoComposicion {
        private final String nombre;
        private final Fecha fechaNacimiento;   // Composición: Empleado TIENE UNA Fecha
        private final Fecha fechaContratacion;
        private static int totalEmpleados = 0; // Variable static compartida por la clase

        public EmpleadoComposicion(String nombre, Fecha nacimiento, Fecha contratacion) {
            this.nombre = nombre;
            this.fechaNacimiento = nacimiento;
            this.fechaContratacion = contratacion;
            totalEmpleados++;
        }

        public static int obtenerTotalEmpleados() {
            return totalEmpleados;
        }

        @Override
        public String toString() {
            return String.format("%s | Nac: %s | Contratado: %s",
                    nombre, fechaNacimiento, fechaContratacion);
        }
    }

    // --- 3. ENUMERACIÓN AVANZADA CON CAMPOS Y CONSTRUCTOR ---
    enum Libro {
        JHTP7("Cómo programar en Java 7e", "2008"),
        JAVA26("Java 26 Moderno + Funcional", "2026"),
        CLRS("Introduction to Algorithms", "2022");

        private final String titulo;
        private final String anio;

        Libro(String titulo, String anio) {
            this.titulo = titulo;
            this.anio = anio;
        }

        public String obtenerTitulo() { return titulo; }
        public String obtenerAnio()   { return anio; }
    }

    public static void main(String[] args) {
        Tiempo2 t1 = new Tiempo2(13, 27, 6);
        Tiempo2 tCopia = new Tiempo2(t1);
        System.out.printf("Universal: %s | Estándar: %s | Copia: %s%n",
                t1.aStringUniversal(), t1, tCopia);

        // Composición + static
        EmpleadoComposicion emp = new EmpleadoComposicion(
                "Sofía Mora", new Fecha(7, 24, 1998), new Fecha(3, 12, 2026));
        System.out.println("\nComposición: " + emp);
        System.out.println("Instancias static creadas: " + EmpleadoComposicion.obtenerTotalEmpleados());

        // Enum avanzado + EnumSet.range + static import
        System.out.println("\nCatálogo enum:");
        for (Libro l : EnumSet.range(Libro.JHTP7, Libro.JAVA26)) {
            System.out.printf("  %-8s -> %s (%s)%n", l, l.obtenerTitulo(), l.obtenerAnio());
        }
        System.out.printf("static import Math: sqrt(900) = %.1f, PI = %.4f%n", sqrt(900.0), PI);
    }
}
