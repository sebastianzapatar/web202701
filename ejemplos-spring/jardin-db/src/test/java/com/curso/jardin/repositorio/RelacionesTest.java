package com.curso.jardin.repositorio;

import com.curso.jardin.modelo.Abeja;
import com.curso.jardin.modelo.Flor;
import com.curso.jardin.modelo.Jardin;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.data.domain.Sort;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Las TRES relaciones contra una base de datos real (H2):
 *   @OneToMany / @ManyToOne  (Jardin 1 ── * Flor)
 *   @ManyToMany              (Abeja * ── * Flor, tabla abeja_flor_favorita)
 *
 * Patrón de cada prueba: guardar → em.flush() (ejecuta el SQL) → em.clear() (olvida la memoria)
 * → volver a leer. Así comprobamos lo que QUEDÓ en las tablas, no lo que hay en memoria.
 */
@DataJpaTest
class RelacionesTest {

    @Autowired private TestEntityManager em;
    @Autowired private JardinRepository jardines;
    @Autowired private FlorRepository flores;
    @Autowired private AbejaRepository abejas;

    private Long idBotanico;
    private Long idGirasol;
    private Long idRosa;

    @BeforeEach
    void sembrar() {
        Jardin botanico = new Jardin("Jardín Botánico", "Medellín");
        Flor girasol = new Flor("Girasol", "amarillo", 30);
        Flor rosa = new Flor("Rosa", "rojo", 20);
        botanico.plantar(girasol);
        botanico.plantar(rosa);
        jardines.save(botanico);                      // cascade PERSIST → 1 jardín + 2 flores

        Abeja melisa = new Abeja("Melisa", "Norte");
        Abeja zumbo = new Abeja("Zumbo", "Sur");
        melisa.agregarFavorita(girasol);
        melisa.agregarFavorita(rosa);
        zumbo.agregarFavorita(girasol);
        abejas.saveAll(List.of(melisa, zumbo));      // 3 filas en abeja_flor_favorita

        em.flush();
        em.clear();
        idBotanico = botanico.getId();
        idGirasol = girasol.getId();
        idRosa = rosa.getId();
    }

    // ===================== @OneToMany / @ManyToOne =====================

    @Test
    void cascadePersistGuardoLasFloresConSuClaveForanea() {
        Flor girasol = flores.findById(idGirasol).orElseThrow();
        assertEquals("Jardín Botánico", girasol.getJardin().getNombre()); // flores.jardin_id → jardines.id
    }

    @Test
    void elJardinVeSusFloresDesdeElLadoInversoOrdenadasPorId() {
        Jardin botanico = jardines.findConFloresById(idBotanico).orElseThrow();
        assertEquals(List.of("Girasol", "Rosa"), botanico.getFlores().stream().map(Flor::getNombre).toList());
    }

    @Test
    void consultaDerivadaQueAtraviesaElManyToOne() {
        List<Flor> delBotanico = flores.findByJardinId(idBotanico, Sort.by("nombre").descending());
        assertEquals(List.of("Rosa", "Girasol"), delBotanico.stream().map(Flor::getNombre).toList());
    }

    @Test
    void mudarUnaFlorDeJardinCambiaSuClaveForanea() {
        Jardin huerta = jardines.save(new Jardin("Huerta Escolar", "Envigado"));
        Flor rosa = flores.findById(idRosa).orElseThrow();
        rosa.getJardin().arrancar(rosa);
        huerta.plantar(rosa);                                   // UPDATE flores SET jardin_id = ?
        em.flush();
        em.clear();

        assertEquals(1, jardines.findConFloresById(idBotanico).orElseThrow().getFlores().size());
        assertEquals("Huerta Escolar", flores.findById(idRosa).orElseThrow().getJardin().getNombre());
    }

    // ===================== @ManyToMany =====================

    @Test
    void laAbejaVeSusFavoritasDesdeElLadoDueno() {
        Abeja melisa = abejas.findAllByOrderByIdAsc().getFirst();
        assertEquals(List.of("Girasol", "Rosa"), melisa.getFloresFavoritas().stream().map(Flor::getNombre).toList());
    }

    @Test
    void laFlorVeSusAbejasDesdeElLadoInverso() {
        Flor girasol = flores.findById(idGirasol).orElseThrow();
        assertEquals(2, girasol.getAbejas().size()); // Melisa y Zumbo
    }

    @Test
    void consultaDerivadaQueAtraviesaElManyToMany() {
        List<Abeja> dePrefierenRosa = abejas.findByFloresFavoritasIdOrderByIdAsc(idRosa);
        assertEquals(List.of("Melisa"), dePrefierenRosa.stream().map(Abeja::getNombre).toList());
    }

    @Test
    void quitarUnaFavoritaBorraSoloLaFilaDeLaTablaIntermedia() {
        Abeja melisa = abejas.findAllByOrderByIdAsc().getFirst();
        melisa.quitarFavorita(flores.findById(idGirasol).orElseThrow()); // DELETE FROM abeja_flor_favorita ...
        em.flush();
        em.clear();

        assertEquals(1, abejas.findAllByOrderByIdAsc().getFirst().getFloresFavoritas().size());
        assertTrue(flores.existsById(idGirasol)); // la FLOR sigue existiendo
    }
}
