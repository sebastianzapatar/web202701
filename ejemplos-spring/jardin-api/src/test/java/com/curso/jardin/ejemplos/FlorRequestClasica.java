package com.curso.jardin.ejemplos;

import java.util.Objects;

/**
 * EJEMPLO DIDÁCTICO: el DTO FlorRequest escrito como CLASE TRADICIONAL.
 *
 * Compáralo con la versión record (dto/FlorRequest.java), que ocupa UNA línea útil:
 *     public record FlorRequest(String nombre, String color, int nectarMl) { }
 *
 * Todo lo que ves aquí abajo, el record lo genera automáticamente:
 * atributos private final, constructor, "getters", equals, hashCode y toString.
 * Si mañana agregamos un atributo y olvidamos actualizar equals/hashCode/toString,
 * tendremos un bug silencioso. Con un record eso es imposible.
 */
public final class FlorRequestClasica {

    // 1. Atributos privados e inmutables (encapsulamiento, Cap. 3 y Cap. 8)
    private final String nombre;
    private final String color;
    private final int nectarMl;

    // 2. Constructor con todos los atributos
    public FlorRequestClasica(String nombre, String color, int nectarMl) {
        this.nombre = nombre;
        this.color = color;
        this.nectarMl = nectarMl;
    }

    // 3. Métodos de acceso (el record los llama nombre(), color(), nectarMl())
    public String nombre() {
        return nombre;
    }

    public String color() {
        return color;
    }

    public int nectarMl() {
        return nectarMl;
    }

    // 4. equals: dos DTO son iguales si TODOS sus datos son iguales
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof FlorRequestClasica otra)) {   // pattern matching de instanceof
            return false;
        }
        return nectarMl == otra.nectarMl
                && Objects.equals(nombre, otra.nombre)
                && Objects.equals(color, otra.color);
    }

    // 5. hashCode: SIEMPRE coherente con equals (necesario para HashMap y HashSet)
    @Override
    public int hashCode() {
        return Objects.hash(nombre, color, nectarMl);
    }

    // 6. toString: para imprimir el objeto de forma legible
    @Override
    public String toString() {
        return "FlorRequestClasica[nombre=" + nombre + ", color=" + color + ", nectarMl=" + nectarMl + "]";
    }
}
