package com.curso.jardin.excepcion;

/**
 * La abeja pidió una flor que no existe.
 * Ya NO lleva @ResponseStatus: hereda de JardinException y el ManejadorErrores
 * la convierte en 404 porque su tipo es NO_ENCONTRADO.
 */
public class FlorNoEncontradaException extends JardinException {

    public FlorNoEncontradaException(Long id) {
        super(TipoError.NO_ENCONTRADO, "Flor no encontrada", "FLOR_NO_ENCONTRADA",
                "No existe una flor con id " + id);
    }
}
