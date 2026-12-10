package com.curso.jardin.servicio;

import com.curso.jardin.dto.FlorRequest;
import com.curso.jardin.dto.FlorResponse;
import com.curso.jardin.error.FlorNoEncontradaException;
import com.curso.jardin.error.JardinNoEncontradoException;
import com.curso.jardin.error.NectarInsuficienteException;
import com.curso.jardin.error.NombreDuplicadoException;
import com.curso.jardin.mapper.AbejaMapperImpl;
import com.curso.jardin.mapper.FlorMapperImpl;
import com.curso.jardin.modelo.Flor;
import com.curso.jardin.modelo.Jardin;
import com.curso.jardin.repositorio.JardinRepository;
import com.curso.jardin.repositorio.FlorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.context.annotation.Import;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Las MISMAS reglas de negocio que en jardin-api, ahora probadas contra una base de datos H2.
 * @Import agrega el FlorService a la mini-aplicación que levanta @DataJpaTest.
 */
@DataJpaTest
@Import({FlorService.class, FlorMapperImpl.class, AbejaMapperImpl.class}) // + los mappers que genera MapStruct
class FlorServiceTest {

    @Autowired
    private FlorService servicio;

    @Autowired
    private FlorRepository repositorio;

    @Autowired
    private JardinRepository jardines;

    // Permite forzar el SQL (flush) y vaciar la memoria de Hibernate (clear)
    // para comprobar que el dato REALMENTE llegó a la base de datos.
    @Autowired
    private TestEntityManager em;

    private Long idGirasol;
    private Long idLavanda;
    private Long idJardin;
    private Long idHuerta;

    @BeforeEach
    void sembrar() {
        Jardin jardin = new Jardin("Jardín Botánico", "Medellín");
        Flor girasol = new Flor("Girasol", "amarillo", 30);
        Flor lavanda = new Flor("Lavanda", "morado", 8);
        jardin.plantar(girasol);
        jardin.plantar(lavanda);
        idJardin = jardines.save(jardin).getId();
        idHuerta = jardines.save(new Jardin("Huerta Escolar", "Envigado")).getId();
        idGirasol = girasol.getId();
        idLavanda = lavanda.getId();
    }

    @Test
    void laAbejaConsumeNectarYElCambioQuedaEnLaBaseDeDatos() {
        servicio.visitar(idGirasol, 5);

        em.flush();   // ejecuta el UPDATE pendiente (dirty checking)
        em.clear();   // olvida los objetos en memoria: la próxima lectura va a la BD

        assertEquals(25, repositorio.findById(idGirasol).orElseThrow().getNectarMl()); // 30 - 5
    }

    @Test
    void noSePuedeConsumirMasNectarDelDisponible() {
        assertThrows(NectarInsuficienteException.class, () -> servicio.visitar(idLavanda, 9));
    }

    @Test
    void actualizarReemplazaLosDatosSinLlamarASave() {
        servicio.actualizar(idGirasol, new FlorRequest("Girasol gigante", "dorado", 40, idJardin));
        em.flush();
        em.clear();

        Flor desdeLaBd = repositorio.findById(idGirasol).orElseThrow();
        assertEquals("Girasol gigante", desdeLaBd.getNombre());
        assertEquals(40, desdeLaBd.getNectarMl());
    }

    @Test
    void crearDevuelveElDtoConElIdAsignado() {
        FlorResponse creada = servicio.crear(new FlorRequest("Margarita", "blanco", 15, idJardin));
        assertEquals("Margarita", creada.nombre());
        assertEquals("Jardín Botánico", creada.jardinNombre()); // el mapper "aplanó" el jardín
        assertEquals(3, repositorio.count());
    }

    @Test
    void actualizarPuedeMudarLaFlorDeJardin() {
        servicio.actualizar(idGirasol, new FlorRequest("Girasol", "amarillo", 30, idHuerta));
        em.flush();
        em.clear();
        assertEquals("Huerta Escolar", repositorio.findById(idGirasol).orElseThrow().getJardin().getNombre());
    }

    @Test
    void crearEnUnJardinQueNoExisteLanzaExcepcion() {
        assertThrows(JardinNoEncontradoException.class,
                () -> servicio.crear(new FlorRequest("Margarita", "blanco", 15, 999L)));
    }

    @Test
    void noSePuedenPlantarDosFloresConElMismoNombre() {
        assertThrows(NombreDuplicadoException.class,
                () -> servicio.crear(new FlorRequest("LAVANDA", "morado", 3, idJardin)));
    }

    @Test
    void actualizarConElNombreDeOtraFlorLanzaExcepcion() {
        assertThrows(NombreDuplicadoException.class,
                () -> servicio.actualizar(idGirasol, new FlorRequest("Lavanda", "amarillo", 30, idJardin)));
    }

    @Test
    void pedirOEliminarUnaFlorInexistenteLanzaExcepcion() {
        assertThrows(FlorNoEncontradaException.class, () -> servicio.obtener(999L));
        assertThrows(FlorNoEncontradaException.class, () -> servicio.eliminar(999L));
    }
}
