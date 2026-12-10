package com.curso.jardin.error;

/** Se pidió (o se quiso plantar en) un jardín que no existe → 404. */
public class JardinNoEncontradoException extends RecursoNoEncontradoException {

    public JardinNoEncontradoException(Long id) {
        super("Jardín no encontrado", "JARDIN_NO_ENCONTRADO", "No existe un jardín con id " + id);
    }
}
