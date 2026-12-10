package com.curso.jardin.error;

/** Se pidió una abeja que no existe → 404. */
public class AbejaNoEncontradaException extends RecursoNoEncontradoException {

    public AbejaNoEncontradaException(Long id) {
        super("Abeja no encontrada", "ABEJA_NO_ENCONTRADA", "No existe una abeja con id " + id);
    }
}
