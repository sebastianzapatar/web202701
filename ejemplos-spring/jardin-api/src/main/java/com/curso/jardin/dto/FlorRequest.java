package com.curso.jardin.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

/**
 * DTO (Data Transfer Object): lo que el CLIENTE envía en el cuerpo (body) de un POST o PUT.
 *
 * ¿Por qué no recibir directamente un Flor?
 *   - El cliente NO debe decidir el id (lo asigna el servidor).
 *   - Aquí ponemos las reglas de validación de la entrada sin "ensuciar" el modelo.
 *
 * Las anotaciones vienen de la dependencia "Validation" (spring-boot-starter-validation)
 * que elegimos en Spring Initializr. Si el JSON no las cumple, Spring responde
 * automáticamente 400 Bad Request y NUNCA llega a ejecutarse nuestro código.
 *
 * JSON esperado:
 *   {"nombre":"Margarita","color":"blanco","nectarMl":15}
 */
public record FlorRequest(

        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 40, message = "El nombre admite máximo 40 caracteres")
        String nombre,

        @NotBlank(message = "El color es obligatorio")
        String color,

        @PositiveOrZero(message = "El néctar no puede ser negativo")
        int nectarMl
) {
}
