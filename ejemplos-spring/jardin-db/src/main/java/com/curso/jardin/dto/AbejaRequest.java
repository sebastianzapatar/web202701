package com.curso.jardin.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** DTO de ENTRADA para crear una abeja: {"nombre":"Melisa","colmena":"Norte"} */
public record AbejaRequest(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 40, message = "El nombre admite máximo 40 caracteres")
        String nombre,

        @NotBlank(message = "La colmena es obligatoria")
        @Size(max = 40, message = "La colmena admite máximo 40 caracteres")
        String colmena
) {
}
