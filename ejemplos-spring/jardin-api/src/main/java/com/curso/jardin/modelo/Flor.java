package com.curso.jardin.modelo;

/**
 * MODELO (entidad del dominio): una flor del jardín.
 *
 * Es un record (Cap. 11): una clase inmutable que Java completa por nosotros con
 * constructor, getters id(), nombre(), color(), nectarMl(), equals, hashCode y toString.
 *
 * Spring (con la librería Jackson) convierte automáticamente este objeto Java a JSON:
 *   new Flor(1L, "Girasol", "amarillo", 30)
 *        ↓
 *   {"id":1,"nombre":"Girasol","color":"amarillo","nectarMl":30}
 *
 * @param id        identificador único que asigna el repositorio
 * @param nombre    nombre común de la flor
 * @param color     color principal de los pétalos
 * @param nectarMl  mililitros de néctar disponibles para las abejas
 */
public record Flor(Long id, String nombre, String color, int nectarMl) {

    /**
     * Como el record es inmutable, no tiene setters: para "cambiar" el néctar
     * devolvemos una NUEVA flor con el mismo id y el nuevo valor (patrón "wither").
     */
    public Flor conNectar(int nuevoNectarMl) {
        return new Flor(id, nombre, color, nuevoNectarMl);
    }

    /** Devuelve una copia de esta flor con el id indicado (lo usa el repositorio al guardar). */
    public Flor conId(Long nuevoId) {
        return new Flor(nuevoId, nombre, color, nectarMl);
    }
}
