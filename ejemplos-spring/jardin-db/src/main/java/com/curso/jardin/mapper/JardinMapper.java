package com.curso.jardin.mapper;

import com.curso.jardin.dto.JardinRequest;
import com.curso.jardin.dto.JardinResponse;
import com.curso.jardin.dto.JardinResumenResponse;
import com.curso.jardin.modelo.Jardin;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

import java.util.List;

/**
 * MAPPER de jardines.
 *
 * uses = FlorMapper.class: para convertir List<Flor> → List<FlorResumenResponse>,
 * MapStruct REUTILIZA FlorMapper.aResumen(...) (composición de mappers).
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        uses = FlorMapper.class)
public interface JardinMapper {

    /** expression: un campo CALCULADO con código Java (no existe "cantidadFlores" en la entidad). */
    @Mapping(target = "cantidadFlores", expression = "java(jardin.getFlores().size())")
    JardinResponse aResponse(Jardin jardin);

    @Mapping(target = "cantidadFlores", expression = "java(jardin.getFlores().size())")
    JardinResumenResponse aResumen(Jardin jardin);

    List<JardinResumenResponse> aResumen(List<Jardin> jardines);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "flores", ignore = true)
    Jardin aEntidad(JardinRequest request);
}
