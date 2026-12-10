package com.curso.jardin.repositorio;

import com.curso.jardin.modelo.Flor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

/**
 * REPOSITORIO con SPRING DATA JPA.
 *
 * En jardin-api escribimos FlorRepositoryEnMemoria a mano (~60 líneas con un Map).
 * Aquí NO hay clase que implemente esta interfaz: Spring Data la crea AL ARRANCAR.
 *
 * JpaRepository<Flor, Long>  →  <tipo de la entidad, tipo del @Id>
 * y ya trae listos, entre otros:
 *   findAll()               → SELECT * FROM flores
 *   findAll(Sort)           → ... ORDER BY <lo que pida el cliente>
 *   findAll(Pageable)       → ... ORDER BY ... OFFSET ? ROWS FETCH FIRST ? ROWS ONLY  (+ un COUNT)
 *   findById(id)            → SELECT * FROM flores WHERE id = ?          (devuelve Optional)
 *   save(flor)              → INSERT si no tiene id · UPDATE si ya lo tiene
 *   deleteById(id)          → DELETE FROM flores WHERE id = ?
 *   existsById(id) · count()
 */
public interface FlorRepository extends JpaRepository<Flor, Long> {

    // ===== 1. CONSULTAS DERIVADAS: Spring lee el NOMBRE del método y escribe el SQL =====

    /** ¿Ya existe una flor con ese nombre? (sin importar mayúsculas) */
    boolean existsByNombreIgnoreCase(String nombre);

    /** ...¿y que NO sea la flor que estoy actualizando? */
    boolean existsByNombreIgnoreCaseAndIdNot(String nombre, Long id);

    /** Orden FIJO escrito en el nombre: SELECT ... WHERE nectar_ml >= ? ORDER BY nectar_ml DESC */
    List<Flor> findByNectarMlGreaterThanEqualOrderByNectarMlDesc(int minimo);

    // ===== 2. ORDEN y PÁGINAS DINÁMICOS: el CLIENTE decide (?sort=...&page=...&size=...) =====
    //
    // @EntityGraph(attributePaths = "jardin"): trae el JARDÍN de cada flor en LA MISMA consulta
    // (LEFT JOIN). Sin esto, el mapper pediría jardin.getNombre() flor por flor y Hibernate haría
    // 1 consulta para las flores + 1 por cada jardín distinto: el famoso problema "N+1".

    /** SELECT ... FROM flores LEFT JOIN jardines ... ORDER BY <orden> */
    @Override
    @EntityGraph(attributePaths = "jardin")
    List<Flor> findAll(Sort orden);

    @Override
    @EntityGraph(attributePaths = "jardin")
    Page<Flor> findAll(Pageable pagina);

    /** SELECT ... WHERE UPPER(color) = UPPER(?) ORDER BY <orden> */
    @EntityGraph(attributePaths = "jardin")
    List<Flor> findByColorIgnoreCase(String color, Sort orden);

    /** Lo mismo, pero devolviendo solo UNA página (Page = datos + total de elementos y páginas) */
    @EntityGraph(attributePaths = "jardin")
    Page<Flor> findByColorIgnoreCase(String color, Pageable pagina);

    /** CONSULTA A TRAVÉS DE LA RELACIÓN: "jardinId" = flor.jardin.id → WHERE f.jardin_id = ? */
    @EntityGraph(attributePaths = "jardin")
    List<Flor> findByJardinId(Long jardinId, Sort orden);

    // ===== 3. CONSULTA ESCRITA A MANO con JPQL (se consulta la CLASE Flor, no la tabla) =====

    /** Total de néctar del jardín. COALESCE: si no hay flores, SUM da null → devolvemos 0. */
    @Query("SELECT COALESCE(SUM(f.nectarMl), 0) FROM Flor f")
    long sumarNectar();
}
