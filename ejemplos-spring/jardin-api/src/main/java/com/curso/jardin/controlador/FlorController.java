package com.curso.jardin.controlador;

import com.curso.jardin.dto.FlorRequest;
import com.curso.jardin.dto.VisitaRequest;
import com.curso.jardin.modelo.Flor;
import com.curso.jardin.servicio.FlorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

/**
 * CONTROLADOR REST: la "puerta" del jardín por donde entran las abejas (clientes).
 *
 * @RestController = @Controller + @ResponseBody:
 *   lo que devuelva cada método se convierte en JSON en el cuerpo de la respuesta.
 * @RequestMapping("/api/flores"): prefijo común de todas las rutas de esta clase.
 *
 *   Método  Ruta                          Acción                       Respuesta
 *   ------  ----------------------------  ---------------------------  ------------------
 *   GET     /api/flores                   listar todas                 200 OK
 *   GET     /api/flores/{id}              ver una                      200 OK / 404
 *   POST    /api/flores                   crear                        201 Created / 400
 *   PUT     /api/flores/{id}              reemplazar                   200 OK / 400 / 404
 *   DELETE  /api/flores/{id}              eliminar                     204 No Content / 404
 *   POST    /api/flores/{id}/visitas      la abeja consume néctar      200 OK / 404 / 409
 *
 * @RequiredArgsConstructor (Lombok) genera el constructor para el atributo final:
 *   public FlorController(FlorService servicio) { this.servicio = servicio; }
 * y Spring lo usa para inyectar el FlorService (inyección de dependencias).
 */
@RestController
@RequestMapping("/api/flores")
@RequiredArgsConstructor
public class FlorController {

    // Inyección de dependencias: Spring nos entrega el FlorService que creó.
    private final FlorService servicio;

    @GetMapping
    public List<Flor> listar() {
        return servicio.listar(); // List<Flor> → arreglo JSON [ {...}, {...} ]
    }

    @GetMapping("/{id}")
    public Flor obtener(@PathVariable Long id) {
        // @PathVariable toma el {id} de la URL: /api/flores/2 → id = 2
        return servicio.obtener(id);
    }

    @PostMapping
    public ResponseEntity<Flor> crear(@Valid @RequestBody FlorRequest datos) {
        // @RequestBody: convierte el JSON del cuerpo en un objeto FlorRequest.
        // @Valid: ejecuta @NotBlank, @PositiveOrZero... → si fallan, 400 Bad Request.
        Flor creada = servicio.crear(datos);

        // Buena práctica REST: responder 201 Created + cabecera Location con la URL del nuevo recurso.
        URI ubicacion = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(creada.id())
                .toUri();
        return ResponseEntity.created(ubicacion).body(creada);
    }

    @PutMapping("/{id}")
    public Flor actualizar(@PathVariable Long id, @Valid @RequestBody FlorRequest datos) {
        return servicio.actualizar(id, datos);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        servicio.eliminar(id);
        return ResponseEntity.noContent().build(); // 204: se hizo, no hay nada que devolver
    }

    @PostMapping("/{id}/visitas")
    public Flor visitar(@PathVariable Long id, @Valid @RequestBody VisitaRequest visita) {
        return servicio.visitar(id, visita.ml());
    }
}
