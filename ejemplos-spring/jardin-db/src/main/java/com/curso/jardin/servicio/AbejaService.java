package com.curso.jardin.servicio;

import com.curso.jardin.dto.AbejaRequest;
import com.curso.jardin.dto.AbejaResponse;
import com.curso.jardin.error.AbejaNoEncontradaException;
import com.curso.jardin.error.FlorNoEncontradaException;
import com.curso.jardin.mapper.AbejaMapper;
import com.curso.jardin.modelo.Abeja;
import com.curso.jardin.modelo.Flor;
import com.curso.jardin.repositorio.AbejaRepository;
import com.curso.jardin.repositorio.FlorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * SERVICIO de abejas: administra la relación MUCHOS-A-MUCHOS con Flor.
 * Agregar o quitar una favorita = INSERT o DELETE en la tabla intermedia abeja_flor_favorita.
 */
@Service
@Transactional
@RequiredArgsConstructor
public class AbejaService {

    private final AbejaRepository repositorio;
    private final FlorRepository flores;
    private final AbejaMapper mapper;

    @Transactional(readOnly = true)
    public List<AbejaResponse> listar() {
        return mapper.aResponse(repositorio.findAllByOrderByIdAsc());
    }

    @Transactional(readOnly = true)
    public AbejaResponse obtener(Long id) {
        return mapper.aResponse(buscarConFlores(id));
    }

    public AbejaResponse crear(AbejaRequest datos) {
        return mapper.aResponse(repositorio.save(mapper.aEntidad(datos)));
    }

    /** INSERT INTO abeja_flor_favorita (abeja_id, flor_id). Idempotente: es un Set, no duplica. */
    public AbejaResponse agregarFavorita(Long abejaId, Long florId) {
        Abeja abeja = buscarConFlores(abejaId);
        abeja.agregarFavorita(buscarFlor(florId));
        return mapper.aResponse(abeja);
    }

    /** DELETE FROM abeja_flor_favorita WHERE abeja_id = ? AND flor_id = ? */
    public AbejaResponse quitarFavorita(Long abejaId, Long florId) {
        Abeja abeja = buscarConFlores(abejaId);
        abeja.quitarFavorita(buscarFlor(florId));
        return mapper.aResponse(abeja);
    }

    private Abeja buscarConFlores(Long id) {
        return repositorio.findConFloresById(id).orElseThrow(() -> new AbejaNoEncontradaException(id));
    }

    private Flor buscarFlor(Long id) {
        return flores.findById(id).orElseThrow(() -> new FlorNoEncontradaException(id));
    }
}
