package com.curso.jardin.servicio;

import com.curso.jardin.config.JardinProperties;
import com.curso.jardin.config.JardinProperties.FlorInicial;
import com.curso.jardin.dto.FlorRequest;
import com.curso.jardin.excepcion.FlorNoEncontradaException;
import com.curso.jardin.excepcion.NectarInsuficienteException;
import com.curso.jardin.modelo.Flor;
import com.curso.jardin.repositorio.FlorRepositoryEnMemoria;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Prueba unitaria SIN Spring: como el servicio recibe el repositorio por constructor,
 * podemos crearlo con "new" y probar las reglas de negocio en milisegundos.
 */
class FlorServiceTest {

    private FlorService servicio;

    @BeforeEach
    void prepararJardin() {
        // Cada prueba arranca con un jardín nuevo: Girasol(30), Lavanda(8), Rosa(20).
        // En la app real estas flores vienen de application.yml; aquí las creamos a mano
        // (el record JardinProperties se construye con new, sin Spring).
        JardinProperties jardin = new JardinProperties(List.of(
                new FlorInicial("Girasol", "amarillo", 30),
                new FlorInicial("Lavanda", "morado", 8),
                new FlorInicial("Rosa", "rojo", 20)));
        servicio = new FlorService(new FlorRepositoryEnMemoria(jardin));
    }

    @Test
    void elJardinArrancaConTresFlores() {
        assertEquals(3, servicio.listar().size());
    }

    @Test
    void crearAsignaElSiguienteId() {
        Flor margarita = servicio.crear(new FlorRequest("Margarita", "blanco", 15));
        assertEquals(4L, margarita.id());
    }

    @Test
    void laAbejaConsumeNectar() {
        Flor girasol = servicio.visitar(1L, 5);
        assertEquals(25, girasol.nectarMl()); // 30 - 5
    }

    @Test
    void noSePuedeConsumirMasNectarDelDisponible() {
        // Lavanda solo tiene 8 ml
        assertThrows(NectarInsuficienteException.class, () -> servicio.visitar(2L, 9));
    }

    @Test
    void pedirUnaFlorInexistenteLanzaExcepcion() {
        assertThrows(FlorNoEncontradaException.class, () -> servicio.obtener(99L));
    }
}
