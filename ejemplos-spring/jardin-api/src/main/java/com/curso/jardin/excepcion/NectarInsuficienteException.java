package com.curso.jardin.excepcion;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Regla de negocio: una abeja no puede llevarse más néctar del que tiene la flor.
 * Spring la traduce a 409 Conflict (la petición es válida, pero choca con el estado actual).
 */
@ResponseStatus(HttpStatus.CONFLICT)
public class NectarInsuficienteException extends RuntimeException {

    public NectarInsuficienteException(String nombreFlor, int disponible, int pedido) {
        super("La flor " + nombreFlor + " solo tiene " + disponible
                + " ml de néctar y la abeja pidió " + pedido + " ml");
    }
}
