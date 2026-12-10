package com.curso.jardin.dto;

/** Una flor en VERSIÓN CORTA, para listarla DENTRO de un jardín o de una abeja (sin repetir el jardín). */
public record FlorResumenResponse(Long id, String nombre, String color, int nectarMl) {
}
