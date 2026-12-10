package com.curso.jardin.error;

/** La abeja pidió una flor que no existe → 404 (tipo NO_ENCONTRADO). */
public class FlorNoEncontradaException extends RecursoNoEncontradoException {

    public FlorNoEncontradaException(Long id) {
        super("Flor no encontrada", "FLOR_NO_ENCONTRADA", "No existe una flor con id " + id);
    }
}
