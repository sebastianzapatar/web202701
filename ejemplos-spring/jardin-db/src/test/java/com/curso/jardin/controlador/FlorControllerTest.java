package com.curso.jardin.controlador;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.contains;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * La API COMPLETA por HTTP (controlador → servicio → repositorio → H2), con las 8 flores sembradas.
 * MockMvc simula las peticiones sin abrir un puerto. @Transactional deshace los cambios de cada prueba.
 */
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class FlorControllerTest {

    @Autowired
    private MockMvc mvc;

    // ===================== CONTRATO JSON =====================

    @Test
    void elJsonConservaLosCamposDeJardinApiYAgregaElJardin() throws Exception {
        mvc.perform(get("/api/flores/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nombre").value("Girasol"))
                .andExpect(jsonPath("$.color").value("amarillo"))
                .andExpect(jsonPath("$.nectarMl").value(30))
                .andExpect(jsonPath("$.jardinId").value(1))                       // @ManyToOne "aplanado"
                .andExpect(jsonPath("$.jardinNombre").value("Jardín Botánico"));  // por FlorMapper
    }

    @Test
    void crearResponde201ConLocation() throws Exception {
        mvc.perform(post("/api/flores").contentType("application/json")
                        .content("{\"nombre\":\"Margarita\",\"color\":\"blanco\",\"nectarMl\":15,\"jardinId\":2}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.jardinNombre").value("Huerta Escolar"));
    }

    @Test
    void crearEnUnJardinInexistenteResponde404() throws Exception {
        mvc.perform(post("/api/flores").contentType("application/json")
                        .content("{\"nombre\":\"Margarita\",\"color\":\"blanco\",\"nectarMl\":15,\"jardinId\":99}"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.title").value("Jardín no encontrado"));
    }

    // ===================== ORDEN =====================

    @Test
    void sinSortSeOrdenaPorId() throws Exception {
        mvc.perform(get("/api/flores"))
                .andExpect(jsonPath("$.length()").value(8))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[7].id").value(8));
    }

    @Test
    void ordenarPorNectarDeMayorAMenor() throws Exception {
        mvc.perform(get("/api/flores").param("sort", "nectarMl,desc"))
                .andExpect(jsonPath("$[0].nombre").value("Girasol"))          // 30 ml
                .andExpect(jsonPath("$[7].nombre").value("Diente de león"));  // 6 ml
    }

    @Test
    void filtrarPorColorYOrdenarPorNombre() throws Exception {
        mvc.perform(get("/api/flores").param("color", "AMARILLO").param("sort", "nombre"))
                .andExpect(jsonPath("$[*].nombre", contains("Diente de león", "Girasol")));
    }

    // ===================== PAGINACIÓN =====================

    @Test
    void paginaPorDefectoTrae5FloresOrdenadasPorId() throws Exception {
        mvc.perform(get("/api/flores/pagina"))
                .andExpect(jsonPath("$.contenido.length()").value(5))
                .andExpect(jsonPath("$.pagina").value(0))
                .andExpect(jsonPath("$.totalElementos").value(8))
                .andExpect(jsonPath("$.totalPaginas").value(2))
                .andExpect(jsonPath("$.ultima").value(false))
                .andExpect(jsonPath("$.orden").value("id: ASC"));
    }

    @Test
    void segundaPaginaDe3OrdenadaPorNectar() throws Exception {
        // Orden por néctar desc: 30, 25, 20 | 18, 15, 12 | 8, 6  → la página 1 es la del medio
        mvc.perform(get("/api/flores/pagina").param("page", "1").param("size", "3").param("sort", "nectarMl,desc"))
                .andExpect(jsonPath("$.contenido[*].nectarMl", contains(18, 15, 12)))
                .andExpect(jsonPath("$.totalPaginas").value(3));
    }

    @Test
    void elTamanoDePaginaTieneUnMaximo() throws Exception {
        mvc.perform(get("/api/flores/pagina").param("size", "100000"))
                .andExpect(jsonPath("$.tamano").value(50)); // spring.data.web.pageable.max-page-size
    }

    // ===================== CONSULTAS =====================

    @Test
    void nectarTotalConJpql() throws Exception {
        mvc.perform(get("/api/flores/nectar-total"))
                .andExpect(jsonPath("$.nectarTotalMl").value(134));
    }

    @Test
    void ordenarPorUnCampoQueNoExisteResponde400() throws Exception {
        mvc.perform(get("/api/flores/pagina").param("sort", "precio"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.title").value("Orden inválido"));
    }
}
