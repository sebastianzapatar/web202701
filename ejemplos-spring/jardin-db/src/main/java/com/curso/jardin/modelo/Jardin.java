package com.curso.jardin.modelo;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * ENTIDAD Jardin: el lado "UNO" de la relación UNO-A-MUCHOS con Flor.
 *
 *        Jardin  1 ───────── *  Flor
 *     (un jardín tiene muchas flores; cada flor está en UN jardín)
 *
 * En la base de datos NO hay ninguna columna "flores" en la tabla jardines:
 * la relación vive en la tabla flores, en la columna jardin_id (la CLAVE FORÁNEA).
 *
 *   jardines                     flores
 *   ┌────┬────────────────┐      ┌────┬──────────┬───────────┐
 *   │ id │ nombre         │      │ id │ nombre   │ jardin_id │──► jardines.id
 *   ├────┼────────────────┤      ├────┼──────────┼───────────┤
 *   │  1 │ Jardín Botánico│◄─────│  1 │ Girasol  │     1     │
 *   │  2 │ Huerta Escolar │◄──┐  │  2 │ Lavanda  │     1     │
 *   └────┴────────────────┘   └──│  6 │ Jazmín   │     2     │
 *                                └────┴──────────┴───────────┘
 */
@Entity
@Table(name = "jardines")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Jardin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 60)
    private String nombre;

    @Column(nullable = false, length = 60)
    private String ubicacion;

    /**
     * @OneToMany(mappedBy = "jardin"): "esta lista es el ESPEJO del atributo 'jardin' de Flor".
     *   mappedBy = lado INVERSO: no crea columnas; quien manda (lado DUEÑO) es Flor.jardin.
     *
     * cascade = PERSIST: al guardar un jardín NUEVO, se guardan también sus flores nuevas.
     *   (No usamos ALL + orphanRemoval porque una flor puede MUDARSE a otro jardín:
     *    con orphanRemoval, sacarla de esta lista la BORRARÍA de la base de datos.)
     *
     * @OrderBy("id"): al cargar la lista, Hibernate agrega ORDER BY id.
     * Por defecto @OneToMany es LAZY: la lista se carga solo cuando se usa.
     */
    @OneToMany(mappedBy = "jardin", cascade = CascadeType.PERSIST)
    @OrderBy("id")
    private List<Flor> flores = new ArrayList<>();

    public Jardin(String nombre, String ubicacion) {
        this.nombre = nombre;
        this.ubicacion = ubicacion;
    }

    /**
     * Método de AYUDA para mantener sincronizados LOS DOS LADOS de la relación.
     * Hibernate solo guarda lo que dice el lado dueño (flor.jardin), pero en memoria
     * queremos que jardin.getFlores() también esté al día.
     */
    public void plantar(Flor flor) {
        flores.add(flor);
        flor.setJardin(this);
    }

    /** Saca la flor de este jardín (no la borra de la base de datos). */
    public void arrancar(Flor flor) {
        flores.remove(flor);
        flor.setJardin(null);
    }
}
