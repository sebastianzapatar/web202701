package com.curso.jardin.mapper;

import com.curso.jardin.dto.FlorRequest;
import com.curso.jardin.dto.FlorResponse;
import com.curso.jardin.dto.FlorResumenResponse;
import com.curso.jardin.modelo.Flor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.util.List;

/**
 * MAPPER de flores con MapStruct: convierte entidad ↔ DTO.
 *
 * Solo DECLARAMOS los métodos (es una interfaz). Al compilar, MapStruct ESCRIBE la clase
 * FlorMapperImpl con todos los getters/constructores. Puedes verla en:
 *   build/generated/sources/annotationProcessor/java/main/com/curso/jardin/mapper/FlorMapperImpl.java
 *
 * componentModel = SPRING          → FlorMapperImpl lleva @Component: Spring la INYECTA donde se pida.
 * unmappedTargetPolicy = ERROR     → si un campo del DESTINO queda sin llenar, NO COMPILA.
 *                                    (Mejor un error al compilar que un null silencioso en producción.)
 *
 * Por NOMBRE: los campos que se llaman igual (nombre, color, nectarMl) se copian solos.
 * Con @Mapping: los que se llaman distinto o vienen de un objeto anidado.
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface FlorMapper {

    // ===================== ENTIDAD → DTO (salida) =====================

    /** "Aplana" el jardín: flor.getJardin().getId() → jardinId, flor.getJardin().getNombre() → jardinNombre */
    @Mapping(target = "jardinId", source = "jardin.id")
    @Mapping(target = "jardinNombre", source = "jardin.nombre")
    FlorResponse aResponse(Flor flor);

    /** Para listas: MapStruct genera el for que llama a aResponse(...) por cada flor. */
    List<FlorResponse> aResponse(List<Flor> flores);

    /** Versión corta (dentro de un jardín o de una abeja): todos los campos coinciden por nombre. */
    FlorResumenResponse aResumen(Flor flor);

    // ===================== DTO → ENTIDAD (entrada) =====================

    /**
     * Crea una Flor NUEVA a partir del request.
     *   id      → lo asigna la base de datos       → ignore
     *   jardin  → el request trae solo jardinId; el SERVICIO busca el Jardin y lo planta → ignore
     *   abejas  → una flor nueva no tiene abejas    → ignore
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "jardin", ignore = true)
    @Mapping(target = "abejas", ignore = true)
    Flor aEntidad(FlorRequest request);

    /**
     * ACTUALIZA una flor que ya existe (@MappingTarget): copia nombre, color y nectarMl
     * sobre el MISMO objeto. Dentro de @Transactional, el dirty checking hace el UPDATE.
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "jardin", ignore = true)
    @Mapping(target = "abejas", ignore = true)
    void actualizar(FlorRequest request, @MappingTarget Flor flor);
}
