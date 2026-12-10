package com.curso.jardin.repositorio;

import com.curso.jardin.modelo.Jardin;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/** Repositorio de jardines (lado "uno" de la relación con Flor). */
public interface JardinRepository extends JpaRepository<Jardin, Long> {

    /**
     * Todos los jardines CON sus flores en una sola consulta (LEFT JOIN flores).
     * El nombre "findAllByOrderByIdAsc" es una consulta derivada: SELECT ... ORDER BY id.
     */
    @EntityGraph(attributePaths = "flores")
    List<Jardin> findAllByOrderByIdAsc();

    /** Un jardín con sus flores ya cargadas. "ConFlores" es solo un nombre descriptivo entre find y By. */
    @EntityGraph(attributePaths = "flores")
    Optional<Jardin> findConFloresById(Long id);
}
