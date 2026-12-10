package com.curso.jardin.repositorio;

import com.curso.jardin.modelo.Abeja;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/** Repositorio de abejas (lado DUEÑO de la relación muchos-a-muchos con Flor). */
public interface AbejaRepository extends JpaRepository<Abeja, Long> {

    /** Todas las abejas con sus flores favoritas en una sola consulta (JOIN a la tabla intermedia). */
    @EntityGraph(attributePaths = "floresFavoritas")
    List<Abeja> findAllByOrderByIdAsc();

    @EntityGraph(attributePaths = "floresFavoritas")
    Optional<Abeja> findConFloresById(Long id);

    /**
     * CONSULTA DERIVADA QUE ATRAVIESA UN @ManyToMany:
     * "las abejas cuya colección floresFavoritas contiene la flor con este id".
     *   SELECT a.* FROM abejas a
     *   JOIN abeja_flor_favorita af ON af.abeja_id = a.id
     *   WHERE af.flor_id = ? ORDER BY a.id
     */
    List<Abeja> findByFloresFavoritasIdOrderByIdAsc(Long florId);
}
