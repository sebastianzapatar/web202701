package com.curso.jardin.excepcion;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Se lanza cuando la abeja pide una flor que no existe.
 *
 * Hereda de RuntimeException (Cap. 9: herencia) y @ResponseStatus le indica a Spring
 * que, si esta excepción escapa del controlador, responda 404 Not Found.
 */
@ResponseStatus(HttpStatus.NOT_FOUND)
public class FlorNoEncontradaException extends RuntimeException {

    public FlorNoEncontradaException(Long id) {
        super("No existe una flor con id " + id); // llama al constructor de la superclase
    }
}
