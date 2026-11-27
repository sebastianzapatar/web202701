package com.curso.jardin.servicio;

import com.curso.jardin.dto.FlorRequest;
import com.curso.jardin.excepcion.FlorNoEncontradaException;
import com.curso.jardin.excepcion.NectarInsuficienteException;
import com.curso.jardin.modelo.Flor;
import com.curso.jardin.repositorio.FlorRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * SERVICIO: aquí viven las REGLAS DE NEGOCIO del jardín.
 *
 * No sabe nada de HTTP (eso es trabajo del controlador) ni de cómo se guardan
 * los datos (eso es trabajo del repositorio). Solo decide QUÉ está permitido.
 *
 * Anotaciones de LOMBOK (escriben código por nosotros al compilar):
 *   @RequiredArgsConstructor → genera un constructor con todos los atributos "final":
 *                              public FlorService(FlorRepository repositorio) { this.repositorio = repositorio; }
 *                              Spring lo usa para la INYECCIÓN DE DEPENDENCIAS.
 *   @Slf4j                   → genera: private static final org.slf4j.Logger log = LoggerFactory.getLogger(FlorService.class);
 *                              para escribir mensajes en la consola con log.info(...).
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class FlorService {

    // COMPOSICIÓN (Cap. 8): el servicio TIENE-UN repositorio.
    // Declaramos el tipo como la INTERFAZ, no como la clase concreta.
    // Al ser "final", @RequiredArgsConstructor lo incluye en el constructor generado.
    private final FlorRepository repositorio;

    public List<Flor> listar() {
        return repositorio.buscarTodas();
    }

    public Flor obtener(Long id) {
        // DEBUG: detalle fino que NO se muestra por defecto (el nivel por defecto es INFO).
        // Para verlo: logging.level.com.curso.jardin=DEBUG en application.properties
        log.debug("Buscando la flor con id {}", id);
        // orElseThrow (Optional, Cap. 11): si no existe, lanzamos nuestra excepción → 404
        return repositorio.buscarPorId(id)
                .orElseThrow(() -> new FlorNoEncontradaException(id));
    }

    public Flor crear(FlorRequest datos) {
        Flor nueva = new Flor(null, datos.nombre(), datos.color(), datos.nectarMl());
        Flor guardada = repositorio.guardar(nueva); // el repositorio asigna el id
        log.info("Se plantó {} con id {}", guardada.nombre(), guardada.id());
        return guardada;
    }

    public Flor actualizar(Long id, FlorRequest datos) {
        obtener(id); // si no existe → 404 antes de reemplazar
        Flor actualizada = new Flor(id, datos.nombre(), datos.color(), datos.nectarMl());
        return repositorio.guardar(actualizada);
    }

    public void eliminar(Long id) {
        if (!repositorio.eliminar(id)) {
            throw new FlorNoEncontradaException(id);
        }
    }

    /**
     * La ABEJA visita la flor y consume néctar.
     * Regla de negocio: no puede llevarse más de lo que hay.
     */
    public Flor visitar(Long id, int ml) {
        Flor flor = obtener(id);
        if (ml > flor.nectarMl()) {
            log.warn("Visita rechazada: {} tiene {} ml y la abeja pidió {} ml", flor.nombre(), flor.nectarMl(), ml);
            throw new NectarInsuficienteException(flor.nombre(), flor.nectarMl(), ml);
        }
        Flor visitada = repositorio.guardar(flor.conNectar(flor.nectarMl() - ml));
        log.info("Una abeja se llevó {} ml de {}: quedan {} ml", ml, flor.nombre(), visitada.nectarMl());
        return visitada;
    }
}
