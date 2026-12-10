package com.curso.jardin.dto;

/** Una abeja SIN sus flores: para GET /api/flores/{id}/abejas (lado inverso del @ManyToMany). */
public record AbejaResumenResponse(Long id, String nombre, String colmena) {
}
