package com.curso.jardin.repositorio;

import com.curso.jardin.modelo.Flor;
import com.curso.jardin.modelo.Jardin;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * @DataJpaTest levanta SOLO la capa de datos (entidades + repositorios) sobre H2 en memoria.
 * Cada prueba corre en una transacción que se DESHACE (rollback) al terminar.
 */
@DataJpaTest
class FlorRepositoryTest {

    @Autowired
    private FlorRepository repositorio;

    @Autowired
    private JardinRepository jardines;

    private Jardin jardin;

    @BeforeEach
    void sembrar() {
        // Toda flor necesita un jardín (@ManyToOne optional = false): primero el jardín
        jardin = new Jardin("Jardín de prueba", "Aula 101");
        jardin.plantar(new Flor("Girasol", "amarillo", 30));
        jardin.plantar(new Flor("Lavanda", "morado", 8));
        jardin.plantar(new Flor("Diente de león", "Amarillo", 12));
        jardines.save(jardin); // cascade PERSIST guarda también las 3 flores
    }

    @Test
    void saveAsignaElIdGeneradoPorLaBaseDeDatos() {
        Flor margarita = new Flor("Margarita", "blanco", 15);
        jardin.plantar(margarita);
        assertNull(margarita.getId());
        assertNotNull(repositorio.save(margarita).getId());
    }

    @Test
    void consultaDerivadaPorColorConOrdenDinamico() {
        List<Flor> amarillas = repositorio.findByColorIgnoreCase("AMARILLO", Sort.by("nombre"));
        assertEquals(List.of("Diente de león", "Girasol"), amarillas.stream().map(Flor::getNombre).toList());
    }

    @Test
    void consultaDerivadaConOrdenFijoEnElNombre() {
        List<Flor> generosas = repositorio.findByNectarMlGreaterThanEqualOrderByNectarMlDesc(10);
        assertEquals(List.of(30, 12), generosas.stream().map(Flor::getNectarMl).toList());
    }

    @Test
    void findAllConPageableDevuelveUnaPagina() {
        Page<Flor> pagina = repositorio.findAll(PageRequest.of(0, 2, Sort.by(Sort.Direction.DESC, "nectarMl")));

        assertEquals(List.of("Girasol", "Diente de león"), pagina.map(Flor::getNombre).getContent());
        assertEquals(3, pagina.getTotalElements());
        assertEquals(2, pagina.getTotalPages());
        assertFalse(pagina.isLast());
    }

    @Test
    void existsByNombreIgnoraMayusculas() {
        assertTrue(repositorio.existsByNombreIgnoreCase("GIRASOL"));
        assertFalse(repositorio.existsByNombreIgnoreCase("Margarita"));
    }

    @Test
    void laRestriccionUniqueDeLaTablaRechazaNombresRepetidos() {
        // saveAndFlush fuerza el INSERT YA (sin esperar al final de la transacción)
        Flor repetida = new Flor("Girasol", "dorado", 5);
        jardin.plantar(repetida);
        assertThrows(DataIntegrityViolationException.class, () -> repositorio.saveAndFlush(repetida));
    }

    @Test
    void consultaJpqlSumaTodoElNectar() {
        assertEquals(50, repositorio.sumarNectar()); // 30 + 8 + 12
    }

    @Test
    void sumarNectarDevuelveCeroSiElJardinEstaVacio() {
        // Primero se sacan de la LISTA del jardín: si siguieran en jardin.getFlores(), el cascade
        // PERSIST las volvería a guardar al hacer flush ("revivirían"). Lo mismo hace FlorService.eliminar.
        jardin.getFlores().clear();
        repositorio.deleteAll();
        assertEquals(0, repositorio.sumarNectar());
    }
}
