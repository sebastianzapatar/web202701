package com.curso.jardin.servicio;

import com.curso.jardin.dto.FlorResponse;
import com.curso.jardin.dto.JardinRequest;
import com.curso.jardin.dto.JardinResponse;
import com.curso.jardin.dto.JardinResumenResponse;
import com.curso.jardin.error.JardinNoEncontradoException;
import com.curso.jardin.mapper.FlorMapper;
import com.curso.jardin.mapper.JardinMapper;
import com.curso.jardin.modelo.Jardin;
import com.curso.jardin.repositorio.FlorRepository;
import com.curso.jardin.repositorio.JardinRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/** SERVICIO de jardines: el lado "uno" de @OneToMany. */
@Service
@Transactional
@RequiredArgsConstructor
public class JardinService {

    private final JardinRepository repositorio;
    private final FlorRepository flores;
    private final JardinMapper mapper;
    private final FlorMapper florMapper;

    @Transactional(readOnly = true)
    public List<JardinResumenResponse> listar() {
        return mapper.aResumen(repositorio.findAllByOrderByIdAsc());
    }

    /** Un jardín con su lista de flores (@OneToMany cargado con @EntityGraph). */
    @Transactional(readOnly = true)
    public JardinResponse obtener(Long id) {
        return mapper.aResponse(repositorio.findConFloresById(id)
                .orElseThrow(() -> new JardinNoEncontradoException(id)));
    }

    /** Las flores de un jardín, en el orden que pida el cliente: consulta derivada por la relación. */
    @Transactional(readOnly = true)
    public List<FlorResponse> flores(Long id, Sort orden) {
        if (!repositorio.existsById(id)) {
            throw new JardinNoEncontradoException(id);
        }
        return florMapper.aResponse(flores.findByJardinId(id, orden));
    }

    public JardinResponse crear(JardinRequest datos) {
        Jardin guardado = repositorio.save(mapper.aEntidad(datos));
        return mapper.aResponse(guardado);
    }
}
