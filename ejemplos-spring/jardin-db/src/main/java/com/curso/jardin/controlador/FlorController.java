package com.curso.jardin.controlador;

import com.curso.jardin.dto.AbejaResumenResponse;
import com.curso.jardin.dto.FlorRequest;
import com.curso.jardin.dto.FlorResponse;
import com.curso.jardin.dto.PaginaResponse;
import com.curso.jardin.dto.VisitaRequest;
import com.curso.jardin.servicio.FlorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.SortDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Map;

/**
 * CONTROLADOR REST del jardín.
 *
 *   Método  Ruta                                   Acción                          Respuesta
 *   ------  -------------------------------------  ------------------------------  ----------------
 *   GET     /api/flores?color=&sort=               listar (filtro y orden)         200 / 400
 *   GET     /api/flores/pagina?page=&size=&sort=   una página                      200 / 400
 *   GET     /api/flores/{id}                       ver una                         200 / 404
 *   POST    /api/flores                            crear (INSERT)                  201 / 400 / 409
 *   PUT     /api/flores/{id}                       reemplazar (UPDATE)             200 / 400 / 404 / 409
 *   DELETE  /api/flores/{id}                       eliminar (DELETE)               204 / 404
 *   POST    /api/flores/{id}/visitas               la abeja consume néctar         200 / 404 / 409
 *   GET     /api/flores/con-nectar?min=10          consulta derivada (orden fijo)  200
 *   GET     /api/flores/nectar-total               consulta @Query (JPQL)          200
 *   GET     /api/flores/{id}/abejas                abejas que la prefieren (N:M)   200 / 404
 *
 * Fíjate: aquí NO hay try/catch. Los errores (400, 404, 409, 500) los resuelve
 * error/ManejadorErrores para TODOS los controladores a la vez.
 */
@RestController
@RequestMapping("/api/flores")
@RequiredArgsConstructor
public class FlorController {

    private final FlorService servicio;

    /**
     * @SortDefault: si el cliente no envía ?sort=..., se ordena por id.
     * Spring convierte ?sort=nectarMl,desc&sort=nombre en un objeto Sort automáticamente.
     */
    @GetMapping
    public List<FlorResponse> listar(@RequestParam(required = false) String color,
                                     @SortDefault(sort = "id") Sort orden) {
        return servicio.listar(color, orden);
    }

    /**
     * @PageableDefault: sin parámetros → página 0, 5 flores, ordenadas por id.
     * Spring convierte ?page=1&size=3&sort=nombre en un objeto Pageable.
     * El máximo de size lo limita application.yml (spring.data.web.pageable.max-page-size).
     */
    @GetMapping("/pagina")
    public PaginaResponse<FlorResponse> pagina(@RequestParam(required = false) String color,
                                               @PageableDefault(size = 5, sort = "id") Pageable pagina) {
        return servicio.paginar(color, pagina);
    }

    @GetMapping("/{id}")
    public FlorResponse obtener(@PathVariable Long id) {
        return servicio.obtener(id);
    }

    @PostMapping
    public ResponseEntity<FlorResponse> crear(@Valid @RequestBody FlorRequest datos) {
        FlorResponse creada = servicio.crear(datos);
        URI ubicacion = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(creada.id())
                .toUri();
        return ResponseEntity.created(ubicacion).body(creada);
    }

    @PutMapping("/{id}")
    public FlorResponse actualizar(@PathVariable Long id, @Valid @RequestBody FlorRequest datos) {
        return servicio.actualizar(id, datos);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        servicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/visitas")
    public FlorResponse visitar(@PathVariable Long id, @Valid @RequestBody VisitaRequest visita) {
        return servicio.visitar(id, visita.ml());
    }

    @GetMapping("/con-nectar")
    public List<FlorResponse> conNectar(@RequestParam(defaultValue = "0") int min) {
        return servicio.conNectarMinimo(min);
    }

    @GetMapping("/nectar-total")
    public Map<String, Long> nectarTotal() {
        return Map.of("nectarTotalMl", servicio.nectarTotal());
    }

    /** Lado INVERSO del @ManyToMany: las abejas que tienen esta flor como favorita. */
    @GetMapping("/{id}/abejas")
    public List<AbejaResumenResponse> abejas(@PathVariable Long id) {
        return servicio.abejasQueLaPrefieren(id);
    }
}
