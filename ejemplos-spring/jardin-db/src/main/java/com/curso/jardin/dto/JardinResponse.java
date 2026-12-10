package com.curso.jardin.dto;

import java.util.List;

/**
 * DTO de SALIDA de un jardín CON sus flores (GET /api/jardines/{id}).
 * Las flores van en versión resumen: sin volver a incluir el jardín (no hay ciclo).
 */
public record JardinResponse(Long id, String nombre, String ubicacion,
                             int cantidadFlores, List<FlorResumenResponse> flores) {
}
