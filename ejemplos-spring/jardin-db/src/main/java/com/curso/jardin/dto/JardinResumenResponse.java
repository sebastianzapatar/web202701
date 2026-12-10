package com.curso.jardin.dto;

/** Un jardín SIN la lista de flores, solo cuántas tiene (GET /api/jardines). */
public record JardinResumenResponse(Long id, String nombre, String ubicacion, int cantidadFlores) {
}
