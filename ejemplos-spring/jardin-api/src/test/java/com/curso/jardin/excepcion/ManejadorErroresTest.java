package com.curso.jardin.excepcion;

import com.curso.jardin.controlador.FlorController;
import com.curso.jardin.servicio.FlorService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Pruebas del MANEJADOR CENTRAL: cada error llega como ProblemDetail (application/problem+json)
 * con el código HTTP correcto, un "codigo" estable y sin detalles internos.
 *
 * @WebMvcTest levanta solo la capa web (controlador + @RestControllerAdvice).
 * @MockitoBean reemplaza el servicio por un "doble" al que le decimos qué excepción lanzar.
 */
@WebMvcTest(FlorController.class)
class ManejadorErroresTest {

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private FlorService servicio;

    @Test
    void florInexistenteResponde404() throws Exception {
        when(servicio.obtener(99L)).thenThrow(new FlorNoEncontradaException(99L));

        mvc.perform(get("/api/flores/99"))
                .andExpect(status().isNotFound())
                .andExpect(content().contentType("application/problem+json"))
                .andExpect(jsonPath("$.title").value("Flor no encontrada"))
                .andExpect(jsonPath("$.detail").value("No existe una flor con id 99"))
                .andExpect(jsonPath("$.codigo").value("FLOR_NO_ENCONTRADA"));
    }

    @Test
    void nectarInsuficienteResponde409() throws Exception {
        when(servicio.visitar(anyLong(), anyInt())).thenThrow(new NectarInsuficienteException("Lavanda", 8, 10));

        mvc.perform(post("/api/flores/2/visitas").contentType("application/json").content("{\"ml\": 10}"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.codigo").value("NECTAR_INSUFICIENTE"));
    }

    @Test
    void validacionResponde400ConUnMensajePorCampo() throws Exception {
        mvc.perform(post("/api/flores").contentType("application/json")
                        .content("{\"nombre\":\"\",\"color\":\"azul\",\"nectarMl\":-3}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.codigo").value("DATOS_INVALIDOS"))
                .andExpect(jsonPath("$.errores.nombre").value("El nombre es obligatorio"))
                .andExpect(jsonPath("$.errores.nectarMl").value("El néctar no puede ser negativo"));
    }

    @Test
    void jsonMalFormadoResponde400() throws Exception {
        mvc.perform(post("/api/flores").contentType("application/json").content("{\"nombre\": \"Rosa\", "))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.codigo").value("JSON_MAL_FORMADO"));
    }

    @Test
    void idQueNoEsNumeroResponde400() throws Exception {
        mvc.perform(get("/api/flores/abc"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.codigo").value("PARAMETRO_INVALIDO"));
    }

    @Test
    void errorInesperadoResponde500SinDetallesInternos() throws Exception {
        when(servicio.listar()).thenThrow(new IllegalStateException("NullPointer en la línea 42"));

        mvc.perform(get("/api/flores"))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.codigo").value("ERROR_INTERNO"))
                .andExpect(content().string(not(containsString("línea 42"))));
    }
}
