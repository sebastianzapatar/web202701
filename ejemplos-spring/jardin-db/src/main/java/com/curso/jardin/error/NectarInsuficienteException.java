package com.curso.jardin.error;

/**
 * Regla de negocio: la abeja no puede llevarse más néctar del que tiene la flor.
 * Tipo CONFLICTO → 409 (la petición es válida, pero choca con el estado actual).
 */
public class NectarInsuficienteException extends JardinException {

    public NectarInsuficienteException(String nombreFlor, int disponible, int pedido) {
        super(TipoError.CONFLICTO, "Néctar insuficiente", "NECTAR_INSUFICIENTE",
                "La flor " + nombreFlor + " solo tiene " + disponible
                        + " ml de néctar y la abeja pidió " + pedido + " ml");
    }
}
