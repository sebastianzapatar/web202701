package com.curso.jardin.servicio;

import com.curso.jardin.dto.AbejaResumenResponse;
import com.curso.jardin.dto.FlorRequest;
import com.curso.jardin.dto.FlorResponse;
import com.curso.jardin.dto.PaginaResponse;
import com.curso.jardin.error.FlorNoEncontradaException;
import com.curso.jardin.error.JardinNoEncontradoException;
import com.curso.jardin.error.NectarInsuficienteException;
import com.curso.jardin.error.NombreDuplicadoException;
import com.curso.jardin.mapper.AbejaMapper;
import com.curso.jardin.mapper.FlorMapper;
import com.curso.jardin.modelo.Abeja;
import com.curso.jardin.modelo.Flor;
import com.curso.jardin.modelo.Jardin;
import com.curso.jardin.repositorio.AbejaRepository;
import com.curso.jardin.repositorio.FlorRepository;
import com.curso.jardin.repositorio.JardinRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * SERVICIO de flores: reglas de negocio sobre la base de datos.
 *
 * @Transactional (en la clase): cada método público es una TRANSACCIÓN (todo o nada).
 * readOnly = true en las lecturas. Dirty checking: los cambios a entidades leídas se guardan solos.
 *
 * Las conversiones entidad ↔ DTO las hacen los MAPPERS (FlorMapper, AbejaMapper):
 * el servicio se dedica a las reglas y no a copiar campos.
 * Los errores se LANZAN como excepciones; ManejadorErrores los convierte en HTTP.
 */
@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class FlorService {

    private final FlorRepository repositorio;
    private final JardinRepository jardines;
    private final AbejaRepository abejas;
    private final FlorMapper mapper;
    private final AbejaMapper abejaMapper;

    // ===================== LECTURAS =====================

    @Transactional(readOnly = true)
    public List<FlorResponse> listar(String color, Sort orden) {
        List<Flor> flores = sinTexto(color)
                ? repositorio.findAll(orden)
                : repositorio.findByColorIgnoreCase(color, orden);
        return mapper.aResponse(flores);
    }

    @Transactional(readOnly = true)
    public PaginaResponse<FlorResponse> paginar(String color, Pageable pagina) {
        var resultado = sinTexto(color)
                ? repositorio.findAll(pagina)
                : repositorio.findByColorIgnoreCase(color, pagina);
        // Page.map aplica el mapper a cada flor y conserva los totales de la página
        return PaginaResponse.desde(resultado.map(mapper::aResponse));
    }

    @Transactional(readOnly = true)
    public List<FlorResponse> conNectarMinimo(int minimo) {
        return mapper.aResponse(repositorio.findByNectarMlGreaterThanEqualOrderByNectarMlDesc(minimo));
    }

    @Transactional(readOnly = true)
    public long nectarTotal() {
        return repositorio.sumarNectar();
    }

    @Transactional(readOnly = true)
    public FlorResponse obtener(Long id) {
        return mapper.aResponse(buscar(id));
    }

    /** Lado INVERSO del @ManyToMany: ¿qué abejas tienen esta flor como favorita? */
    @Transactional(readOnly = true)
    public List<AbejaResumenResponse> abejasQueLaPrefieren(Long id) {
        buscar(id); // 404 si la flor no existe
        return abejaMapper.aResumen(abejas.findByFloresFavoritasIdOrderByIdAsc(id));
    }

    // ===================== ESCRITURAS =====================

    public FlorResponse crear(FlorRequest datos) {
        if (repositorio.existsByNombreIgnoreCase(datos.nombre())) {
            throw new NombreDuplicadoException(datos.nombre());              // → 409
        }
        Jardin jardin = buscarJardin(datos.jardinId());                     // → 404 si no existe
        Flor nueva = mapper.aEntidad(datos);                                // DTO → entidad (sin id ni jardín)
        jardin.plantar(nueva);                                              // @ManyToOne: flor.jardin = jardin
        Flor guardada = repositorio.save(nueva);
        log.info("Se plantó {} con id {} en {}", guardada.getNombre(), guardada.getId(), jardin.getNombre());
        return mapper.aResponse(guardada);
    }

    public FlorResponse actualizar(Long id, FlorRequest datos) {
        Flor flor = buscar(id);                                             // → 404
        if (repositorio.existsByNombreIgnoreCaseAndIdNot(datos.nombre(), id)) {
            throw new NombreDuplicadoException(datos.nombre());             // → 409
        }
        mapper.actualizar(datos, flor);                                     // copia nombre, color y néctar
        if (!flor.getJardin().getId().equals(datos.jardinId())) {           // ¿se MUDA de jardín?
            Jardin nuevo = buscarJardin(datos.jardinId());
            flor.getJardin().arrancar(flor);
            nuevo.plantar(flor);                                            // UPDATE flores SET jardin_id = ?
        }
        return mapper.aResponse(flor);                                      // dirty checking hará el UPDATE
    }

    public void eliminar(Long id) {
        Flor flor = buscar(id);
        // La tabla abeja_flor_favorita tiene una FK hacia flores: primero se quitan esas filas.
        // Copiamos el Set (List.copyOf) porque quitarFavorita lo modifica mientras recorremos.
        for (Abeja abeja : List.copyOf(flor.getAbejas())) {
            abeja.quitarFavorita(flor);                                     // DELETE FROM abeja_flor_favorita ...
        }
        // Sacarla de la lista del jardín (lado inverso). Si quedara ahí, el cascade PERSIST la
        // "reviviría" al hacer flush. No usamos arrancar(): pondría jardin_id = null (NOT NULL).
        flor.getJardin().getFlores().remove(flor);
        repositorio.delete(flor);                                           // DELETE FROM flores WHERE id = ?
    }

    /** La ABEJA visita la flor. Regla de negocio: no puede llevarse más néctar del que hay. */
    public FlorResponse visitar(Long id, int ml) {
        Flor flor = buscar(id);
        if (ml > flor.getNectarMl()) {
            log.warn("Visita rechazada: {} tiene {} ml y la abeja pidió {} ml", flor.getNombre(), flor.getNectarMl(), ml);
            throw new NectarInsuficienteException(flor.getNombre(), flor.getNectarMl(), ml); // → 409 + ROLLBACK
        }
        flor.setNectarMl(flor.getNectarMl() - ml);
        log.info("Una abeja se llevó {} ml de {}: quedan {} ml", ml, flor.getNombre(), flor.getNectarMl());
        return mapper.aResponse(flor);
    }

    // ===================== AUXILIARES =====================

    private Flor buscar(Long id) {
        log.debug("Buscando la flor con id {}", id);
        return repositorio.findById(id).orElseThrow(() -> new FlorNoEncontradaException(id));
    }

    private Jardin buscarJardin(Long id) {
        return jardines.findById(id).orElseThrow(() -> new JardinNoEncontradoException(id));
    }

    private static boolean sinTexto(String texto) {
        return texto == null || texto.isBlank();
    }
}
