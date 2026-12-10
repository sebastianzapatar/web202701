package com.curso.jardin.excepcion;

import lombok.Getter;

/**
 * LA EXCEPCIÓN CENTRAL del jardín: la superclase de TODAS nuestras excepciones.
 *
 *                          RuntimeException
 *                                 ▲
 *                     JardinException (abstracta)
 *                    tipo · titulo · codigo
 *                    ▲                       ▲
 *     FlorNoEncontradaException     NectarInsuficienteException
 *        NO_ENCONTRADO                     CONFLICTO
 *
 * ¿Por qué una superclase?
 *   1. ManejadorErrores la atiende con UN SOLO @ExceptionHandler: cualquier excepción nueva
 *      que herede de aquí queda manejada automáticamente (polimorfismo, Cap. 10).
 *   2. Todas llevan la misma información: tipo (→ código HTTP), título y un código estable
 *      ("FLOR_NO_ENCONTRADA") con el que las apps cliente pueden programar.
 *
 * Es ABSTRACTA: nadie lanza un "JardinException" genérico, siempre una subclase concreta.
 * Hereda de RuntimeException (no verificada): no obliga a escribir throws en cada método.
 */
@Getter
public abstract class JardinException extends RuntimeException {

    private final TipoError tipo;   // NO_ENCONTRADO, CONFLICTO... → el manejador elige el código HTTP
    private final String titulo;    // → "title" del ProblemDetail: "Flor no encontrada"
    private final String codigo;    // → "codigo": "FLOR_NO_ENCONTRADA" (estable, para programas)

    protected JardinException(TipoError tipo, String titulo, String codigo, String mensaje) {
        super(mensaje);             // → "detail": "No existe una flor con id 99"
        this.tipo = tipo;
        this.titulo = titulo;
        this.codigo = codigo;
    }
}
