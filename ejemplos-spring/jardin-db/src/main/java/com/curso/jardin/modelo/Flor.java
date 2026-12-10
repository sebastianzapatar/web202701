package com.curso.jardin.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;

/**
 * ENTIDAD JPA: una flor del jardín guardada en la tabla "flores".
 *
 * En jardin-api Flor era un record. Aquí es una CLASE, porque JPA (Hibernate) necesita:
 *   1. Un constructor SIN argumentos   → para crear el objeto al leer una fila.
 *   2. Atributos que se puedan MODIFICAR → para llenarlos y para detectar cambios.
 *   3. Una clase que NO sea final       → para crear "proxies" (subclases) en tiempo de ejecución.
 *
 * RELACIONES:
 *   Flor  *  ──────  1  Jardin   @ManyToOne   (lado DUEÑO: aquí está la columna jardin_id)
 *   Flor  *  ──────  *  Abeja    @ManyToMany  (lado INVERSO: la tabla intermedia la define Abeja)
 *
 * Lombok: @Getter y @Setter, pero NO @Data. @Data genera equals/hashCode/toString con TODOS
 * los atributos: con relaciones, toString() de Flor llamaría al de Jardin, que llama al de
 * sus Flores... → StackOverflowError. Por eso las relaciones se EXCLUYEN de @ToString.
 */
@Entity
@Table(name = "flores", uniqueConstraints = @UniqueConstraint(name = "uk_flores_nombre", columnNames = "nombre"))
@Getter
@Setter
@ToString
@NoArgsConstructor(access = AccessLevel.PROTECTED) // JPA lo necesita; nosotros usamos el otro constructor
public class Flor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 40)
    private String nombre;

    @Column(nullable = false, length = 30)
    private String color;

    @Column(nullable = false)
    private int nectarMl;

    /**
     * MUCHAS flores → UN jardín.
     *   @ManyToOne          : el lado DUEÑO de la relación (el que tiene la clave foránea).
     *   fetch = LAZY        : NO cargar el jardín hasta que se use (por defecto @ManyToOne es EAGER).
     *   optional = false    : toda flor DEBE tener jardín.
     *   @JoinColumn         : nombre de la columna FK en la tabla flores → jardin_id NOT NULL
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "jardin_id", nullable = false)
    @ToString.Exclude
    private Jardin jardin;

    /**
     * MUCHAS flores ↔ MUCHAS abejas: las abejas que tienen esta flor como favorita.
     *   mappedBy = "floresFavoritas": lado INVERSO; la tabla intermedia la define Abeja.
     *   @OrderBy("id"): Hibernate usa un LinkedHashSet ordenado por id.
     */
    @ManyToMany(mappedBy = "floresFavoritas")
    @OrderBy("id")
    @ToString.Exclude
    private Set<Abeja> abejas = new HashSet<>();

    /** Constructor para flores NUEVAS: sin id (lo asigna la BD) y sin jardín (se asigna con Jardin.plantar). */
    public Flor(String nombre, String color, int nectarMl) {
        this.nombre = nombre;
        this.color = color;
        this.nectarMl = nectarMl;
    }
}
