package com.curso.jardin.excepcion;

/**
 * Regla de negocio: la abeja no puede llevarse más néctar del que tiene la flor.
 * Tipo CONFLICTO → el ManejadorErrores responde 409 Conflict.
 */
public class NectarInsuficienteException extends JardinException {

    public NectarInsuficienteException(String nombreFlor, int disponible, int pedido) {
        super(TipoError.CONFLICTO, "Néctar insuficiente", "NECTAR_INSUFICIENTE",
                "La flor " + nombreFlor + " solo tiene " + disponible
                        + " ml de néctar y la abeja pidió " + pedido + " ml");
    }
}
