package com.curso.jardin.controlador;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.contains;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Las RELACIONES vistas desde HTTP, con los datos sembrados de application.yml:
 *   Jardín Botánico (1): Girasol, Lavanda, Rosa, Orquídea, Tulipán
 *   Huerta Escolar  (2): Diente de león, Jazmín, Hortensia
 *   Melisa (1): Girasol, Lavanda, Jazmín · Zumbo (2): Girasol, Rosa · Polen (3): Hortensia
 */
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class JardinYAbejaControllerTest {

    @Autowired
    private MockMvc mvc;

    // ===================== @OneToMany: jardines =====================

    @Test
    void listarJardinesConCuantasFloresTieneCadaUno() throws Exception {
        mvc.perform(get("/api/jardines"))
                .andExpect(jsonPath("$[*].nombre", contains("Jardín Botánico", "Huerta Escolar")))
                .andExpect(jsonPath("$[*].cantidadFlores", contains(5, 3)));
    }

    @Test
    void unJardinTraeSusFloresSinRepetirElJardinEnCadaUna() throws Exception {
        mvc.perform(get("/api/jardines/2"))
                .andExpect(jsonPath("$.flores[*].nombre", contains("Diente de león", "Jazmín", "Hortensia")))
                .andExpect(jsonPath("$.flores[0].jardinNombre").doesNotExist()); // FlorResumenResponse
    }

    @Test
    void lasFloresDeUnJardinSePuedenOrdenar() throws Exception {
        mvc.perform(get("/api/jardines/2/flores").param("sort", "nectarMl,desc"))
                .andExpect(jsonPath("$[*].nombre", contains("Hortensia", "Jazmín", "Diente de león")));
    }

    @Test
    void crearUnJardinYPlantarleUnaFlor() throws Exception {
        mvc.perform(post("/api/jardines").contentType("application/json")
                        .content("{\"nombre\":\"Vivero Central\",\"ubicacion\":\"Bello\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.cantidadFlores").value(0));
    }

    @Test
    void jardinInexistenteResponde404ConSuPropioTitulo() throws Exception {
        mvc.perform(get("/api/jardines/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.title").value("Jardín no encontrado"));
    }

    // ===================== @ManyToMany: abejas =====================

    @Test
    void cadaAbejaTraeSusFloresFavoritas() throws Exception {
        mvc.perform(get("/api/abejas/1"))
                .andExpect(jsonPath("$.nombre").value("Melisa"))
                .andExpect(jsonPath("$.floresFavoritas[*].nombre", contains("Girasol", "Lavanda", "Jazmín")));
    }

    @Test
    void ladoInversoLasAbejasQuePrefierenUnaFlor() throws Exception {
        mvc.perform(get("/api/flores/1/abejas"))                     // Girasol
                .andExpect(jsonPath("$[*].nombre", contains("Melisa", "Zumbo")));
    }

    @Test
    void agregarUnaFavoritaEsIdempotente() throws Exception {
        mvc.perform(put("/api/abejas/3/favoritas/2"))                // Polen + Lavanda
                .andExpect(jsonPath("$.floresFavoritas.length()").value(2));
        mvc.perform(put("/api/abejas/3/favoritas/2"))                // otra vez: sigue en 2 (Set)
                .andExpect(jsonPath("$.floresFavoritas.length()").value(2));
    }

    @Test
    void quitarUnaFavorita() throws Exception {
        mvc.perform(delete("/api/abejas/2/favoritas/1"))             // Zumbo deja el Girasol
                .andExpect(jsonPath("$.floresFavoritas[*].nombre", contains("Rosa")));
    }

    @Test
    void eliminarUnaFlorQueEsFavoritaDeAbejasLimpiaLaTablaIntermedia() throws Exception {
        mvc.perform(delete("/api/flores/1")).andExpect(status().isNoContent()); // Girasol
        mvc.perform(get("/api/abejas/1"))
                .andExpect(jsonPath("$.floresFavoritas[*].nombre", contains("Lavanda", "Jazmín")));
    }
}
