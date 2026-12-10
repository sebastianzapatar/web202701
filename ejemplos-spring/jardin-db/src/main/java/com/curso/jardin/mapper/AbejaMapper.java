package com.curso.jardin.mapper;

import com.curso.jardin.dto.AbejaRequest;
import com.curso.jardin.dto.AbejaResponse;
import com.curso.jardin.dto.AbejaResumenResponse;
import com.curso.jardin.modelo.Abeja;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

import java.util.List;

/**
 * MAPPER de abejas. Convierte el Set<Flor> floresFavoritas en List<FlorResumenResponse>
 * usando FlorMapper.aResumen (uses = FlorMapper.class).
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        uses = FlorMapper.class)
public interface AbejaMapper {

    AbejaResponse aResponse(Abeja abeja);

    List<AbejaResponse> aResponse(List<Abeja> abejas);

    AbejaResumenResponse aResumen(Abeja abeja);

    List<AbejaResumenResponse> aResumen(List<Abeja> abejas);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "floresFavoritas", ignore = true)
    Abeja aEntidad(AbejaRequest request);
}
