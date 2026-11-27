package com.curso.jardin;

import com.curso.jardin.config.JardinProperties;
import com.curso.jardin.servicio.FlorService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Prueba de arranque: levanta TODO el contenedor de Spring leyendo application.yml.
 * (En pruebas, @Autowired sobre atributos es la forma habitual de pedir beans.)
 */
@SpringBootTest
class JardinApiApplicationTests {

	@Autowired
	private JardinProperties propiedades;

	@Autowired
	private FlorService servicio;

	@Test
	void contextLoads() {
		// Si llega aquí, Spring pudo crear e inyectar todos los beans
	}

	@Test
	void lasFloresInicialesVienenDeApplicationYml() {
		assertEquals(3, propiedades.floresIniciales().size());
		assertEquals("Girasol", propiedades.floresIniciales().getFirst().nombre());
		assertEquals(30, propiedades.floresIniciales().getFirst().nectarMl()); // nectar-ml → nectarMl
		assertEquals(3, servicio.listar().size());                             // el repositorio las sembró
	}
}
