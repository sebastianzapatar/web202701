package cap01_intro_java26;

/**
 * CAPÍTULO 1 · Introducción a Java 26 e IntelliJ IDEA
 *
 * En Java 25/26 puedes escribir archivos compactos sin declarar la clase:
 *
 *   void main() {
 *       IO.println("¡Hola desde Java 26!");
 *   }
 *
 * En proyectos estructurados por paquetes dentro de IntelliJ IDEA,
 * usamos clases públicas explícitas como esta para organizar módulos reales.
 */
public class HolaJava26 {

    public static void main(String[] args) {
        // System.out.println funciona en todas las versiones de Java (1 a 26)
        System.out.println("===========================================");
        System.out.println("  Curso Java 26 + IntelliJ IDEA (Deitel)   ");
        System.out.println("===========================================");

        // Consultamos en tiempo de ejecución la versión exacta de la JVM instalada
        String versionJava = System.getProperty("java.version");
        String proveedorJvm = System.getProperty("java.vendor");
        String sistemaOp = System.getProperty("os.name");

        // printf permite incrustar valores con formato limpio y salto portable (%n)
        System.out.printf("Versión activa del JDK : %s%n", versionJava);
        System.out.printf("Proveedor de la JVM    : %s%n", proveedorJvm);
        System.out.printf("Sistema operativo      : %s%n", sistemaOp);

        // Nota sobre Java 26 (marzo 2026):
        // - JEP 504 eliminó definitivamente la antigua API java.applet
        // - JEP 517 agregó soporte nativo de HTTP/3 en HttpClient
        // - JEP 516/522 mejoraron el arranque AOT y el rendimiento del GC G1
        System.out.println("Estado: ¡Entorno listo para compilar y depurar en IntelliJ!");
    }
}
