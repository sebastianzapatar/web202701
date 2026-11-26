package cap06_metodos;

import java.util.Random;

/**
 * CAPÍTULO 6 · Métodos, Random, Enumeraciones (Craps), Alcance y Sobrecarga
 * Basado en Deitel Figs. 6.3, 6.9, 6.11 y 6.13.
 */
public class MetodosYCraps {

    // Campo de instancia para demostrar alcance (shadowing)
    private int x = 1;

    // Generador pseudoaleatorio compartido por la clase
    private static final Random ALEATORIOS = new Random();

    // Enumeración de estados del juego Craps
    private enum Estado { CONTINUA, GANO, PERDIO }

    public static void main(String[] args) {
        MetodosYCraps app = new MetodosYCraps();

        // 1. Múltiples parámetros y promoción automática (int -> double)
        System.out.printf("Máximo entre (4, 9.5, 7.2): %.2f%n", app.maximo(4, 9.5, 7.2));

        // 2. Sobrecarga de métodos: mismo nombre, distinto tipo de parámetro
        System.out.printf("cuadrado(7) [int]      = %d%n", app.cuadrado(7));
        System.out.printf("cuadrado(7.5) [double] = %.2f%n", app.cuadrado(7.5));

        // 3. Alcance: variable local oculta temporalmente al campo x
        app.demostrarAlcance();

        // 4. Simulación del juego de probabilidad Craps
        System.out.println("\n=== Partida de Craps ===");
        app.jugarCraps();
    }

    public double maximo(double a, double b, double c) {
        double max = a;
        if (b > max) max = b;
        if (c > max) max = c;
        return max;
    }

    // Sobrecarga 1: recibe int
    public int cuadrado(int valor) {
        return valor * valor;
    }

    // Sobrecarga 2: recibe double (firma distinta -> permitido)
    public double cuadrado(double valor) {
        return valor * valor;
    }

    public void demostrarAlcance() {
        int x = 25; // oculta (shadows) al campo de instancia this.x (que vale 1)
        System.out.printf("Variable local x = %d | Campo de instancia this.x = %d%n", x, this.x);
    }

    public void jugarCraps() {
        int miPunto = 0;
        Estado estadoJuego;
        int suma = tirarDados();

        // Expresión switch moderna (Java 26)
        estadoJuego = switch (suma) {
            case 7, 11 -> Estado.GANO;
            case 2, 3, 12 -> Estado.PERDIO;
            default -> {
                miPunto = suma;
                System.out.printf("El punto es %d%n", miPunto);
                yield Estado.CONTINUA; // yield devuelve el valor desde un bloque en switch
            }
        };

        while (estadoJuego == Estado.CONTINUA) {
            suma = tirarDados();
            if (suma == miPunto) estadoJuego = Estado.GANO;
            else if (suma == 7)  estadoJuego = Estado.PERDIO;
        }
        System.out.println(estadoJuego == Estado.GANO ? "¡El jugador gana!" : "El jugador pierde.");
    }

    // Fórmula de escalamiento y desplazamiento: desplazamiento + nextInt(escala)
    private int tirarDados() {
        int dado1 = 1 + ALEATORIOS.nextInt(6); // genera 1..6
        int dado2 = 1 + ALEATORIOS.nextInt(6);
        int suma = dado1 + dado2;
        System.out.printf("Tiro: %d + %d = %d%n", dado1, dado2, suma);
        return suma;
    }
}
