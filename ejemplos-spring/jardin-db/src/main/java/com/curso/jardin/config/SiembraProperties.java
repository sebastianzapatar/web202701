package com.curso.jardin.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;

/**
 * DATOS INICIALES del jardín, leídos de application.yml (bloque "siembra:").
 *
 *   YAML                                  Java
 *   siembra:                              SiembraProperties
 *     jardines:                    →        jardines   List<JardinInicial>
 *       - nombre: Jardín Botánico            JardinInicial(nombre, ubicacion, flores)
 *         ubicacion: Medellín
 *         flores:                  →           List<FlorInicial>
 *           - nombre: Girasol ...
 *     abejas:                      →        abejas     List<AbejaInicial>
 *       - nombre: Melisa
 *         flores-favoritas: [Girasol, Lavanda]   (nombres de flores)
 *
 * Records anidados: la configuración se lee una vez y no cambia.
 */
@ConfigurationProperties(prefix = "siembra")
public record SiembraProperties(List<JardinInicial> jardines, List<AbejaInicial> abejas) {

    /** Constructor compacto: si falta una lista en el YAML, usamos una vacía (nunca null). */
    public SiembraProperties {
        jardines = (jardines == null) ? List.of() : List.copyOf(jardines);
        abejas = (abejas == null) ? List.of() : List.copyOf(abejas);
    }

    public record JardinInicial(String nombre, String ubicacion, List<FlorInicial> flores) {
        public JardinInicial {
            flores = (flores == null) ? List.of() : List.copyOf(flores);
        }
    }

    public record FlorInicial(String nombre, String color, int nectarMl) {
    }

    public record AbejaInicial(String nombre, String colmena, List<String> floresFavoritas) {
        public AbejaInicial {
            floresFavoritas = (floresFavoritas == null) ? List.of() : List.copyOf(floresFavoritas);
        }
    }
}
