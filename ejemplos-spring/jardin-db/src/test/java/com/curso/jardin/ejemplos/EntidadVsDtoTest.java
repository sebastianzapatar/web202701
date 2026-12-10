package com.curso.jardin.ejemplos;

import com.curso.jardin.dto.FlorResponse;
import com.curso.jardin.mapper.FlorMapperImpl;
import com.curso.jardin.modelo.Flor;
import com.curso.jardin.modelo.Jardin;
import org.junit.jupiter.api.Test;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.json.JsonMapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * ¿POR QUÉ USAR DTOs Y MAPPERS? Esta prueba lo demuestra.
 *
 * Si el controlador devolviera la ENTIDAD, Jackson (la librería que convierte a JSON) recorrería
 * TODOS sus getters: flor.getJardin() → jardin.getFlores() → flor.getJardin() → ... para siempre.
 * Con el DTO solo viaja lo que decidimos.
 */
class EntidadVsDtoTest {

    private final JsonMapper json = JsonMapper.builder().build();

    private Flor girasolEnElBotanico() {
        Jardin botanico = new Jardin("Jardín Botánico", "Medellín");
        Flor girasol = new Flor("Girasol", "amarillo", 30);
        botanico.plantar(girasol);
        return girasol;
    }

    @Test
    void convertirLaEntidadAJsonEntraEnUnCicloInfinito() {
        JacksonException error = assertThrows(JacksonException.class,
                () -> json.writeValueAsString(girasolEnElBotanico()));
        System.out.println("Error real al convertir la ENTIDAD: " + error.getOriginalMessage());
    }

    @Test
    void convertirElDtoAJsonFuncionaYSoloTraeLoNecesario() {
        FlorResponse dto = new FlorMapperImpl().aResponse(girasolEnElBotanico());
        String texto = json.writeValueAsString(dto);
        System.out.println("JSON del DTO: " + texto);
        assertEquals("{\"id\":null,\"nombre\":\"Girasol\",\"color\":\"amarillo\",\"nectarMl\":30,"
                + "\"jardinId\":null,\"jardinNombre\":\"Jardín Botánico\"}", texto);
    }
}
