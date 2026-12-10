package com.curso.jardin.error;

/**
 * Nivel intermedio de la jerarquía: todos los "no existe" (siempre tipo NO_ENCONTRADO → 404).
 * Abstracta: se lanza una flor, un jardín o una abeja concretos.
 */
public abstract class RecursoNoEncontradoException extends JardinException {

    protected RecursoNoEncontradoException(String titulo, String codigo, String mensaje) {
        super(TipoError.NO_ENCONTRADO, titulo, codigo, mensaje);
    }
}
