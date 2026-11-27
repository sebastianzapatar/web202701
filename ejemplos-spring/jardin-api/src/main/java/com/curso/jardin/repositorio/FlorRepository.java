package com.curso.jardin.repositorio;

import com.curso.jardin.modelo.Flor;

import java.util.List;
import java.util.Optional;

/**
 * REPOSITORIO: el CONTRATO para guardar y leer flores.
 *
 * Es una INTERFAZ, exactamente como PorPagar en el Capítulo 10:
 * dice QUÉ se puede hacer, pero no CÓMO.
 *
 * Hoy la implementación es FlorRepositoryEnMemoria (un Map en la RAM).
 * Mañana podremos crear otra implementación con una base de datos real
 * y el servicio y el controlador NO cambiarán ni una línea → POLIMORFISMO.
 */
public interface FlorRepository {

    /** Devuelve todas las flores del jardín. */
    List<Flor> buscarTodas();

    /** Busca una flor por id; Optional.empty() si no existe (Cap. 11). */
    Optional<Flor> buscarPorId(Long id);

    /** Guarda una flor nueva (sin id) o reemplaza una existente (con id). */
    Flor guardar(Flor flor);

    /** Elimina la flor; devuelve true si existía. */
    boolean eliminar(Long id);
}
