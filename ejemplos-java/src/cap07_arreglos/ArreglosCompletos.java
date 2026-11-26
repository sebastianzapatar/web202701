package cap07_arreglos;

import java.util.Random;

/**
 * CAPÍTULO 7 · Arreglos 1D, for mejorado, Barajar Cartas, Paso por Referencia, 2D y varargs
 * Basado en Deitel Figs. 7.8, 7.9, 7.10, 7.13, 7.17 y 7.20.
 */
public class ArreglosCompletos {

    // Clase interna que representa una carta individual (Diagrama UML: PaqueteDeCartas -> Carta)
    static class Carta {
        private final String cara;
        private final String palo;

        public Carta(String cara, String palo) {
            this.cara = cara;
            this.palo = palo;
        }

        @Override
        public String toString() {
            return cara + " de " + palo;
        }
    }

    // Clase que gestiona un mazo de 52 referencias a objetos Carta
    static class PaqueteDeCartas {
        private static final int NUMERO_DE_CARTAS = 52;
        private static final Random ALEATORIOS = new Random();
        private final Carta[] paquete = new Carta[NUMERO_DE_CARTAS];
        private int cartaActual = 0;

        public PaqueteDeCartas() {
            String[] caras = { "As","Dos","Tres","Cuatro","Cinco","Seis",
                               "Siete","Ocho","Nueve","Diez","Joto","Reina","Rey" };
            String[] palos = { "Corazones", "Diamantes", "Tréboles", "Espadas" };

            // i % 13 recorre las 13 caras | i / 13 cambia entre los 4 palos
            for (int i = 0; i < paquete.length; i++) {
                paquete[i] = new Carta(caras[i % 13], palos[i / 13]);
            }
        }

        public void barajar() {
            cartaActual = 0;
            for (int primera = 0; primera < paquete.length; primera++) {
                int segunda = ALEATORIOS.nextInt(NUMERO_DE_CARTAS);
                Carta temp = paquete[primera];
                paquete[primera] = paquete[segunda];
                paquete[segunda] = temp;
            }
        }

        public Carta repartirCarta() {
            return (cartaActual < paquete.length) ? paquete[cartaActual++] : null;
        }
    }

    public static void main(String[] args) {
        // 1. ENCUESTA Y MANEJO DE ArrayIndexOutOfBoundsException (Fig. 7.8)
        int[] respuestas = { 1, 2, 5, 4, 3, 5, 2, 1, 3, 14 }; // 14 excede el límite
        int[] frecuencia = new int[6]; // índices 1..5

        for (int i = 0; i < respuestas.length; i++) {
            try {
                ++frecuencia[respuestas[i]];
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.printf("Valor fuera de rango en respuestas[%d] = %d%n", i, respuestas[i]);
            }
        }

        // 2. BARAJAR Y REPARTIR 5 CARTAS (Fig. 7.11)
        System.out.println("\n=== Mano de 5 cartas barajadas ===");
        PaqueteDeCartas mazo = new PaqueteDeCartas();
        mazo.barajar();
        for (int i = 0; i < 5; i++) {
            System.out.printf("Carta %d: %s%n", i + 1, mazo.repartirCarta());
        }

        // 3. PASO POR REFERENCIA (arreglo completo) VS. PASO POR VALOR (elemento primitivo)
        int[] numeros = { 1, 2, 3, 4, 5 };
        duplicarArreglo(numeros);     // SÍ modifica el arreglo original -> {2,4,6,8,10}
        duplicarElemento(numeros[3]); // NO modifica numeros[3] (sigue valiendo 8)
        System.out.printf("%nnumeros[3] tras duplicarElemento: %d%n", numeros[3]);

        // 4. ARREGLO BIDIMENSIONAL IRREGULAR (Jagged Array) (Fig. 7.17)
        int[][] irregular = { { 1, 2 }, { 3 }, { 4, 5, 6 } };
        System.out.println("\n=== Matriz irregular 2D ===");
        for (int[] fila : irregular) { // for mejorado sobre filas
            for (int valor : fila) {
                System.out.printf("%d ", valor);
            }
            System.out.println();
        }

        // 5. VARARGS (longitud variable de argumentos) (Fig. 7.20)
        System.out.printf("%nPromedio (2 args): %.2f%n", promedio(10.0, 20.0));
        System.out.printf("Promedio (4 args): %.2f%n", promedio(10.0, 20.0, 30.0, 40.0));
    }

    private static void duplicarArreglo(int[] arr) {
        for (int i = 0; i < arr.length; i++) arr[i] *= 2;
    }

    private static void duplicarElemento(int valor) {
        valor *= 2; // solo cambia la copia local del parámetro
    }

    // double... numeros permite recibir 0, 1 o N valores double como un arreglo
    public static double promedio(double... numeros) {
        if (numeros.length == 0) return 0.0;
        double suma = 0.0;
        for (double n : numeros) suma += n;
        return suma / numeros.length;
    }
}
