package com.curso.jardin.error;

import lombok.Getter;

/**
 * LA EXCEPCIÓN CENTRAL del jardín: la superclase de TODAS nuestras excepciones.
 *
 *                               RuntimeException
 *                                      ▲
 *                          JardinException (abstracta)
 *                          tipo · titulo · codigo
 *              ┌───────────────────────┼───────────────────────────┐
 *   RecursoNoEncontradoException   NectarInsuficienteException   NombreDuplicadoException
 *     (abstracta, NO_ENCONTRADO)        CONFLICTO                    CONFLICTO
 *     ▲          ▲          ▲
 *   Flor…     Jardin…    Abeja…   NoEncontrada/o
 *
 * ¿Por qué una superclase?
 *   1. ManejadorErrores la atiende con UN SOLO @ExceptionHandler: cualquier excepción nueva
 *      que herede de aquí queda manejada automáticamente (polimorfismo, Cap. 10).
 *   2. Todas llevan la misma información: tipo (→ código HTTP), título y un código estable
 *      ("FLOR_NO_ENCONTRADA") con el que las apps cliente pueden programar.
 *   3. El servicio sigue sin saber nada de HTTP: dice el TIPO, no el número 404.
 */
@Getter
public abstract class JardinException extends RuntimeException {

    private final TipoError tipo;   // NO_ENCONTRADO, CONFLICTO... → el manejador elige el código HTTP
    private final String titulo;    // → "title" del ProblemDetail
    private final String codigo;    // → "codigo": "FLOR_NO_ENCONTRADA"

    protected JardinException(TipoError tipo, String titulo, String codigo, String mensaje) {
        super(mensaje);             // → "detail"
        this.tipo = tipo;
        this.titulo = titulo;
        this.codigo = codigo;
    }
}
