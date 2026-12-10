package com.curso.jardin;

import com.curso.jardin.repositorio.AbejaRepository;
import com.curso.jardin.repositorio.FlorRepository;
import com.curso.jardin.repositorio.JardinRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.env.Environment;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Prueba de ARRANQUE: levanta la aplicación completa leyendo application.yml.
 * Sin perfil activo se usa "h2" (spring.profiles.default): las pruebas no necesitan .env ni Docker.
 */
@SpringBootTest
class JardinDbApplicationTests {

    @Autowired
    private Environment entorno;

    @Autowired
    private FlorRepository flores;

    @Autowired
    private JardinRepository jardines;

    @Autowired
    private AbejaRepository abejas;

    @Test
    void sinPerfilActivoSeUsaH2() {
        assertArrayEquals(new String[]{"h2"}, entorno.getDefaultProfiles());
    }

    @Test
    void elSembradorSiembraLoQueDiceApplicationYml() {
        assertEquals(2, jardines.count()); // siembra.jardines
        assertEquals(8, flores.count());   // sus flores
        assertEquals(3, abejas.count());   // siembra.abejas
    }
}
