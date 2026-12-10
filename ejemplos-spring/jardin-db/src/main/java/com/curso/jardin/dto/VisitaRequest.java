package com.curso.jardin.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Positive;

/**
 * Cuerpo de la petición cuando una ABEJA visita una flor para consumir néctar.
 *
 * POST /api/flores/1/visitas
 * {"ml": 5}
 *
 * @param ml mililitros de néctar que la abeja quiere llevarse (entre 1 y 10 por visita)
 */
public record VisitaRequest(

        @Positive(message = "La abeja debe pedir al menos 1 ml")
        @Max(value = 10, message = "Una abeja no puede cargar más de 10 ml por visita")
        int ml
) {
}
