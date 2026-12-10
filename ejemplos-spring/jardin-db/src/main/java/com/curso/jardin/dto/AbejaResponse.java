package com.curso.jardin.dto;

import java.util.List;

/** DTO de SALIDA de una abeja CON sus flores favoritas (lado dueño del @ManyToMany). */
public record AbejaResponse(Long id, String nombre, String colmena,
                            List<FlorResumenResponse> floresFavoritas) {
}
