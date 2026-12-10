package com.curso.jardin.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

/**
 * ENTIDAD Abeja: relación MUCHOS-A-MUCHOS con Flor.
 *
 *        Abeja  * ─────────── *  Flor
 *   (una abeja tiene muchas flores favoritas; una flor es favorita de muchas abejas)
 *
 * Una columna NO alcanza: ni abejas ni flores pueden guardar "una lista".
 * Por eso JPA crea una TABLA INTERMEDIA (join table) con dos claves foráneas:
 *
 *   abejas            abeja_flor_favorita          flores
 *   ┌────┬───────┐    ┌──────────┬─────────┐      ┌────┬─────────┐
 *   │ id │nombre │    │ abeja_id │ flor_id │      │ id │ nombre  │
 *   ├────┼───────┤    ├──────────┼─────────┤      ├────┼─────────┤
 *   │  1 │Melisa │◄───│    1     │    1    │─────►│  1 │ Girasol │
 *   │  2 │Zumbo  │◄─┐ │    1     │    2    │─────►│  2 │ Lavanda │
 *   └────┴───────┘  └─│    2     │    1    │      └────┴─────────┘
 *                     └──────────┴─────────┘
 */
@Entity
@Table(name = "abejas")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Abeja {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 40)
    private String nombre;

    @Column(nullable = false, length = 40)
    private String colmena;

    /**
     * Lado DUEÑO de la relación muchos-a-muchos: aquí se describe la tabla intermedia.
     *   @JoinTable.name               → nombre de la tabla intermedia
     *   joinColumns                   → la FK que apunta a ESTA entidad (abeja_id)
     *   inverseJoinColumns            → la FK que apunta a la OTRA entidad (flor_id)
     * Set (no List): una flor no puede ser favorita dos veces de la misma abeja.
     * Por defecto @ManyToMany es LAZY.
     */
    @ManyToMany
    @JoinTable(
            name = "abeja_flor_favorita",
            joinColumns = @JoinColumn(name = "abeja_id"),
            inverseJoinColumns = @JoinColumn(name = "flor_id"))
    @OrderBy("id")
    private Set<Flor> floresFavoritas = new HashSet<>();

    public Abeja(String nombre, String colmena) {
        this.nombre = nombre;
        this.colmena = colmena;
    }

    /** Métodos de AYUDA: actualizan los DOS lados (Hibernate solo mira el lado dueño: este). */
    public void agregarFavorita(Flor flor) {
        floresFavoritas.add(flor);
        flor.getAbejas().add(this);
    }

    public void quitarFavorita(Flor flor) {
        floresFavoritas.remove(flor);
        flor.getAbejas().remove(this);
    }
}
