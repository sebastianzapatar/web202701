package com.curso.jardin.controlador;

import com.curso.jardin.dto.AbejaRequest;
import com.curso.jardin.dto.AbejaResponse;
import com.curso.jardin.servicio.AbejaService;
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

import java.util.List;

/**
 * CONTROLADOR de abejas (relación MUCHOS-A-MUCHOS con flores).
 *
 *   GET     /api/abejas                              lista con flores favoritas   200
 *   GET     /api/abejas/{id}                         una abeja                    200 / 404
 *   POST    /api/abejas                              crear                        201 / 400
 *   PUT     /api/abejas/{id}/favoritas/{florId}      agregar favorita (INSERT)    200 / 404
 *   DELETE  /api/abejas/{id}/favoritas/{florId}      quitar favorita  (DELETE)    200 / 404
 *
 * PUT (y no POST) para agregar: es IDEMPOTENTE; repetirlo deja el mismo resultado (es un Set).
 */
@RestController
@RequestMapping("/api/abejas")
@RequiredArgsConstructor
public class AbejaController {

    private final AbejaService servicio;

    @GetMapping
    public List<AbejaResponse> listar() {
        return servicio.listar();
    }

    @GetMapping("/{id}")
    public AbejaResponse obtener(@PathVariable Long id) {
        return servicio.obtener(id);
    }

    @PostMapping
    public ResponseEntity<AbejaResponse> crear(@Valid @RequestBody AbejaRequest datos) {
        AbejaResponse creada = servicio.crear(datos);
        return ResponseEntity.created(ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(creada.id()).toUri()).body(creada);
    }

    @PutMapping("/{id}/favoritas/{florId}")
    public AbejaResponse agregarFavorita(@PathVariable Long id, @PathVariable Long florId) {
        return servicio.agregarFavorita(id, florId);
    }

    @DeleteMapping("/{id}/favoritas/{florId}")
    public AbejaResponse quitarFavorita(@PathVariable Long id, @PathVariable Long florId) {
        return servicio.quitarFavorita(id, florId);
    }
}
