package com.curso.jardin.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

/**
 * DTO de ENTRADA: lo que el cliente envía en un POST o PUT de /api/flores.
 *
 * ¿Por qué no recibir directamente la entidad Flor?
 *   - El cliente NO debe decidir el id (lo asigna la base de datos).
 *   - El cliente envía el NÚMERO del jardín (jardinId), no un objeto Jardin completo:
 *     el servicio lo busca en la base de datos (y responde 404 si no existe).
 *   - Las reglas de validación de la entrada no "ensucian" la entidad.
 *
 * JSON esperado:
 *   {"nombre":"Margarita","color":"blanco","nectarMl":15,"jardinId":1}
 */
public record FlorRequest(

        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 40, message = "El nombre admite máximo 40 caracteres")
        String nombre,

        @NotBlank(message = "El color es obligatorio")
        String color,

        @PositiveOrZero(message = "El néctar no puede ser negativo")
        int nectarMl,

        @NotNull(message = "El jardín es obligatorio")
        Long jardinId
) {
}
