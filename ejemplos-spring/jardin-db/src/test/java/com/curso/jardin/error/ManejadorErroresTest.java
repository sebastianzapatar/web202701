package com.curso.jardin.error;

import com.curso.jardin.controlador.FlorController;
import com.curso.jardin.servicio.FlorService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.containsString;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Pruebas del MANEJADOR DE ERRORES: cada error debe llegar como ProblemDetail
 * (application/problem+json) con el código HTTP correcto y SIN detalles internos.
 *
 * @WebMvcTest levanta SOLO la capa web (controlador + @RestControllerAdvice), sin base de datos.
 * @MockitoBean reemplaza el servicio por un "doble" al que le decimos qué excepción lanzar.
 */
@WebMvcTest(FlorController.class)
class ManejadorErroresTest {

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private FlorService servicio;

    @Test
    void florInexistenteResponde404ConProblemDetail() throws Exception {
        when(servicio.obtener(99L)).thenThrow(new FlorNoEncontradaException(99L));

        mvc.perform(get("/api/flores/99"))
                .andExpect(status().isNotFound())
                .andExpect(content().contentType("application/problem+json"))
                .andExpect(jsonPath("$.title").value("Flor no encontrada"))
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.detail").value("No existe una flor con id 99"))
                .andExpect(jsonPath("$.codigo").value("FLOR_NO_ENCONTRADA"));
    }

    @Test
    void reglaDeNegocioResponde409() throws Exception {
        when(servicio.visitar(anyLong(), anyInt()))
                .thenThrow(new NectarInsuficienteException("Lavanda", 8, 10));

        mvc.perform(post("/api/flores/2/visitas").contentType("application/json").content("{\"ml\": 10}"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.title").value("Néctar insuficiente"))
                .andExpect(jsonPath("$.codigo").value("NECTAR_INSUFICIENTE"));
    }

    @Test
    void todaLaFamiliaJardinExceptionPasaPorElMismoManejador() throws Exception {
        when(servicio.crear(any())).thenThrow(new NombreDuplicadoException("Rosa"));     // CONFLICTO
        when(servicio.abejasQueLaPrefieren(7L)).thenThrow(new FlorNoEncontradaException(7L)); // NO_ENCONTRADO

        mvc.perform(post("/api/flores").contentType("application/json")
                        .content("{\"nombre\":\"Rosa\",\"color\":\"rojo\",\"nectarMl\":5,\"jardinId\":1}"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.codigo").value("NOMBRE_DUPLICADO"));
        mvc.perform(get("/api/flores/7/abejas"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.codigo").value("FLOR_NO_ENCONTRADA"));
    }

    @Test
    void validacionResponde400ConUnMapaDeErroresPorCampo() throws Exception {
        // Ni siquiera llega al servicio: @Valid falla antes
        mvc.perform(post("/api/flores").contentType("application/json")
                        .content("{\"nombre\":\"\",\"color\":\"azul\",\"nectarMl\":-3}")) // sin jardinId
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.title").value("Datos inválidos"))
                .andExpect(jsonPath("$.codigo").value("DATOS_INVALIDOS"))
                .andExpect(jsonPath("$.errores.nombre").value("El nombre es obligatorio"))
                .andExpect(jsonPath("$.errores.nectarMl").value("El néctar no puede ser negativo"))
                .andExpect(jsonPath("$.errores.jardinId").value("El jardín es obligatorio"));
    }

    @Test
    void jsonMalFormadoResponde400() throws Exception {
        mvc.perform(post("/api/flores").contentType("application/json").content("{\"nombre\": \"Rosa\", "))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.title").value("JSON mal formado"));
    }

    @Test
    void idQueNoEsNumeroResponde400() throws Exception {
        mvc.perform(get("/api/flores/abc"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.detail").value("El valor 'abc' no es válido para 'id'"));
    }

    @Test
    void errorDeLaBaseDeDatosResponde409SinMostrarElSql() throws Exception {
        when(servicio.crear(any())).thenThrow(new DataIntegrityViolationException(
                "could not execute statement [ERROR: duplicate key value violates unique constraint \"uk_flores_nombre\"]"));

        mvc.perform(post("/api/flores").contentType("application/json")
                        .content("{\"nombre\":\"Rosa\",\"color\":\"rojo\",\"nectarMl\":5,\"jardinId\":1}"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.title").value("Conflicto con los datos guardados"))
                .andExpect(jsonPath("$.codigo").value("CONFLICTO_DE_DATOS"))
                .andExpect(content().string(not(containsString("uk_flores_nombre")))); // nada interno
    }

    @Test
    void errorInesperadoResponde500SinDetallesInternos() throws Exception {
        when(servicio.nectarTotal()).thenThrow(new IllegalStateException("NullPointer en la línea 42"));

        mvc.perform(get("/api/flores/nectar-total"))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.title").value("Error interno"))
                .andExpect(jsonPath("$.codigo").value("ERROR_INTERNO"))
                .andExpect(content().string(not(containsString("línea 42"))));
    }
}
