package com.curso.jardin.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;

/**
 * PROPIEDADES PROPIAS del jardín, leídas desde application.yml.
 *
 * @ConfigurationProperties(prefix = "jardin") le dice a Spring:
 *   "toma todo lo que esté bajo 'jardin:' en el YAML y conviértelo en este objeto".
 *
 *   YAML                          Java
 *   jardin:                       JardinProperties
 *     flores-iniciales:     →       floresIniciales  (List<FlorInicial>)
 *       - nombre: Girasol             FlorInicial("Girasol", "amarillo", 30)
 *         color: amarillo
 *         nectar-ml: 30       →       nectarMl  ("relaxed binding": nectar-ml = nectarMl)
 *
 * Es un record (Módulo 5): la configuración se lee una vez al arrancar y no debe cambiar.
 * Spring la encuentra gracias a @ConfigurationPropertiesScan en JardinApiApplication.
 */
@ConfigurationProperties(prefix = "jardin")
public record JardinProperties(List<FlorInicial> floresIniciales) {

    /**
     * Constructor COMPACTO: si en el YAML no hay "flores-iniciales", Spring pasa null.
     * Lo cambiamos por una lista vacía para no tener NullPointerException.
     * List.copyOf además hace la lista inmodificable.
     */
    public JardinProperties {
        floresIniciales = (floresIniciales == null) ? List.of() : List.copyOf(floresIniciales);
    }

    /** Cada elemento de la lista "flores-iniciales" del YAML. */
    public record FlorInicial(String nombre, String color, int nectarMl) {
    }
}
