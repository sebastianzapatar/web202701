package com.curso.jardin.dto;

/**
 * DTO de SALIDA de una flor.
 *
 * Los cuatro primeros campos son los MISMOS de jardin-api. Se agregan dos campos "aplanados"
 * del jardín: en lugar de anidar el objeto Jardin completo (con TODAS sus flores, que a su vez
 * tienen jardín... → ciclo infinito), enviamos solo lo necesario:
 *
 *   {"id":1,"nombre":"Girasol","color":"amarillo","nectarMl":30,
 *    "jardinId":1,"jardinNombre":"Jardín Botánico"}
 *
 * Lo construye mapper/FlorMapper (MapStruct): jardin.id → jardinId, jardin.nombre → jardinNombre.
 */
public record FlorResponse(Long id, String nombre, String color, int nectarMl,
                           Long jardinId, String jardinNombre) {
}
