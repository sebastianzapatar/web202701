package cap03_clases_objetos;

/**
 * CAPÍTULO 3 · Clase LibroCalificaciones (Deitel Fig. 3.10)
 *
 * Demuestra:
 *  - Encapsulamiento con variable de instancia 'private'
 *  - Constructor personalizado para inicializar el objeto al nacer con 'new'
 *  - Métodos establecer (setter) y obtener (getter)
 */
public class LibroCalificaciones {

    // Atributo privado: oculto para otras clases (protege la integridad del estado)
    private String nombreDelCurso;

    // Constructor: mismo nombre que la clase y SIN tipo de retorno (tampoco void)
    public LibroCalificaciones(String nombreDelCurso) {
        this.nombreDelCurso = nombreDelCurso;
    }

    // Setter: permite modificar el nombre de manera controlada
    public void establecerNombreDelCurso(String nombreDelCurso) {
        if (nombreDelCurso != null && !nombreDelCurso.isBlank()) {
            this.nombreDelCurso = nombreDelCurso;
        }
    }

    // Getter: devuelve el valor actual del atributo privado
    public String obtenerNombreDelCurso() {
        return nombreDelCurso;
    }

    // Comportamiento que reutiliza su propio getter (buena práctica recomendada por Deitel)
    public void mostrarMensaje() {
        System.out.printf("¡Bienvenido al libro de calificaciones para%n%s!%n",
                obtenerNombreDelCurso());
    }
}
