package com.curso.jardin.controlador;

import com.curso.jardin.dto.FlorResponse;
import com.curso.jardin.dto.JardinRequest;
import com.curso.jardin.dto.JardinResponse;
import com.curso.jardin.dto.JardinResumenResponse;
import com.curso.jardin.servicio.JardinService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.SortDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.List;

/**
 * CONTROLADOR de jardines (relación UNO-A-MUCHOS con flores).
 *
 *   GET   /api/jardines                 lista con cantidad de flores          200
 *   GET   /api/jardines/{id}            un jardín CON sus flores               200 / 404
 *   GET   /api/jardines/{id}/flores     las flores del jardín (?sort=)         200 / 404
 *   POST  /api/jardines                 crear                                  201 / 400
 */
@RestController
@RequestMapping("/api/jardines")
@RequiredArgsConstructor
public class JardinController {

    private final JardinService servicio;

    @GetMapping
    public List<JardinResumenResponse> listar() {
        return servicio.listar();
    }

    @GetMapping("/{id}")
    public JardinResponse obtener(@PathVariable Long id) {
        return servicio.obtener(id);
    }

    @GetMapping("/{id}/flores")
    public List<FlorResponse> flores(@PathVariable Long id, @SortDefault(sort = "id") Sort orden) {
        return servicio.flores(id, orden);
    }

    @PostMapping
    public ResponseEntity<JardinResponse> crear(@Valid @RequestBody JardinRequest datos) {
        JardinResponse creado = servicio.crear(datos);
        return ResponseEntity.created(ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(creado.id()).toUri()).body(creado);
    }
}
