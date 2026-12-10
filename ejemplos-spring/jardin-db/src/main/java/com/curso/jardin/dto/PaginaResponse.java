package com.curso.jardin.dto;

import org.springframework.data.domain.Page;

import java.util.List;

/**
 * DTO de SALIDA para respuestas PAGINADAS.
 *
 * ¿Por qué no devolver directamente el Page<FlorResponse> de Spring?
 * Su JSON trae muchos detalles internos (pageable, sort, offset...) que pueden cambiar entre
 * versiones de Spring; el propio Spring Data avisa con un WARN. Con un record decidimos el contrato:
 *
 *   {"contenido":[...], "pagina":0, "tamano":3, "totalElementos":8,
 *    "totalPaginas":3, "ultima":false, "orden":"nectarMl: DESC"}
 *
 * Es un record GENÉRICO (<T>): sirve para paginar flores, abejas o lo que venga.
 */
public record PaginaResponse<T>(
        List<T> contenido,
        int pagina,           // número de página (empieza en 0)
        int tamano,           // cuántos elementos por página
        long totalElementos,  // cuántos hay en total (Spring hizo un SELECT COUNT)
        int totalPaginas,
        boolean ultima,       // ¿hay más páginas después de esta?
        String orden
) {

    public static <T> PaginaResponse<T> desde(Page<T> pagina) {
        return new PaginaResponse<>(
                pagina.getContent(),
                pagina.getNumber(),
                pagina.getSize(),
                pagina.getTotalElements(),
                pagina.getTotalPages(),
                pagina.isLast(),
                pagina.getSort().toString());
    }
}
