/**
 * CAPÍTULO 1 · Archivo Fuente Compacto en Java 25/26 (JEP 512)
 *
 * Este archivo demuestra la sintaxis simplificada de Java moderno para scripts
 * rápidos o tus primeros ejercicios (sin 'public class' ni 'public static').
 *
 * Cómo ejecutarlo desde la terminal con JDK 26 (sin compilar antes con javac):
 *   java src/cap01_intro_java26/HolaCompactoJava26.java
 *
 * En IntelliJ IDEA también puedes pulsar el botón verde ▶ Run al lado de void main().
 */
void main() {
    // IO.println pertenece a java.lang.IO (disponible sin import en Java 25/26)
    IO.println("¡Hola desde un archivo compacto de Java 26!");

    // IO.readln muestra un mensaje y lee una línea de texto sin crear Scanner
    String nombre = IO.readln("¿Cómo te llamas? ");
    IO.println("Bienvenido al curso de Java 26 con IntelliJ IDEA, " + nombre + "!");
}
