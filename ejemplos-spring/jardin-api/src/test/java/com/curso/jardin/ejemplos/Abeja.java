package com.curso.jardin.ejemplos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * EJEMPLO DIDÁCTICO DE LOMBOK: una abeja MUTABLE (su carga de néctar cambia).
 *
 * Como es mutable, NO puede ser un record (los records son inmutables).
 * Sin Lombok tendríamos que escribir ~60 líneas: getters, setters, constructores,
 * equals, hashCode y toString. Con estas 4 anotaciones, Lombok los escribe AL COMPILAR:
 *
 *   @Data               → getNombre()/setNombre(...), getColmena()/setColmena(...),
 *                         getNectarCargadoMl()/setNectarCargadoMl(...),
 *                         equals, hashCode y toString
 *   @NoArgsConstructor  → public Abeja() { }
 *   @AllArgsConstructor → public Abeja(String nombre, String colmena, int nectarCargadoMl)
 *   @Builder            → Abeja.builder().nombre("A-17").colmena("Norte").build()
 *
 * Tip: en IntelliJ abre la ventana "Structure" (Cmd+7 / Alt+7) y verás todos esos
 * métodos aunque no estén escritos en este archivo.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Abeja {

    private String nombre;
    private String colmena;
    private int nectarCargadoMl;

    /** Comportamiento propio: la abeja suma el néctar que recoge en una visita. */
    public void recoger(int ml) {
        this.nectarCargadoMl += ml; // modifica su estado: por eso no es un record
    }
}
