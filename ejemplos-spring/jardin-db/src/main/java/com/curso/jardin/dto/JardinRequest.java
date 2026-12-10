package com.curso.jardin.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** DTO de ENTRADA para crear un jardín: {"nombre":"Vivero Central","ubicacion":"Bello"} */
public record JardinRequest(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 60, message = "El nombre admite máximo 60 caracteres")
        String nombre,

        @NotBlank(message = "La ubicación es obligatoria")
        @Size(max = 60, message = "La ubicación admite máximo 60 caracteres")
        String ubicacion
) {
}
