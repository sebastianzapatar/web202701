package com.curso.jardin.mapper;

import com.curso.jardin.dto.FlorRequest;
import com.curso.jardin.dto.FlorResponse;
import com.curso.jardin.ejemplos.FlorMapperManual;
import com.curso.jardin.modelo.Flor;
import com.curso.jardin.modelo.Jardin;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Prueba UNITARIA del mapper: sin Spring y sin base de datos.
 * FlorMapperImpl es una clase normal (la escribió MapStruct al compilar): se crea con new.
 */
class FlorMapperTest {

    private final FlorMapper mapper = new FlorMapperImpl();
    private final FlorMapperManual manual = new FlorMapperManual();

    private Flor girasolEnElBotanico() {
        Jardin botanico = new Jardin("Jardín Botánico", "Medellín");
        Flor girasol = new Flor("Girasol", "amarillo", 30);
        botanico.plantar(girasol);
        return girasol;
    }

    @Test
    void entidadADtoAplanaElJardin() {
        FlorResponse dto = mapper.aResponse(girasolEnElBotanico());

        assertEquals("Girasol", dto.nombre());               // mismo nombre → automático
        assertEquals(30, dto.nectarMl());
        assertEquals("Jardín Botánico", dto.jardinNombre()); // @Mapping(source = "jardin.nombre")
    }

    @Test
    void siLaFlorNoTieneJardinElCampoQuedaNullSinNullPointerException() {
        FlorResponse dto = mapper.aResponse(new Flor("Suelta", "verde", 1));
        assertNull(dto.jardinNombre()); // MapStruct revisa el null del objeto anidado por nosotros
    }

    @Test
    void dtoAEntidadIgnoraElIdYElJardin() {
        Flor flor = mapper.aEntidad(new FlorRequest("Margarita", "blanco", 15, 1L));

        assertEquals("Margarita", flor.getNombre());
        assertNull(flor.getId());     // lo asignará la base de datos
        assertNull(flor.getJardin()); // lo asigna el servicio con jardin.plantar(flor)
    }

    @Test
    void actualizarModificaElMismoObjeto() {
        Flor girasol = girasolEnElBotanico();
        mapper.actualizar(new FlorRequest("Girasol gigante", "dorado", 40, 1L), girasol);

        assertEquals("Girasol gigante", girasol.getNombre());
        assertEquals("Jardín Botánico", girasol.getJardin().getNombre()); // el jardín no se tocó
    }

    @Test
    void mapStructYElMapperManualProducenExactamenteLoMismo() {
        List<Flor> flores = List.of(girasolEnElBotanico(), new Flor("Suelta", "verde", 1));
        assertEquals(manual.aResponse(flores), mapper.aResponse(flores)); // records: equals por valor
    }
}
