package com.curso.jardin;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * "Guardián de secretos": pruebas que FALLAN si alguien rompe las reglas de seguridad.
 * Si un compañero borra .env del .gitignore o escribe la contraseña en el YAML,
 * ./gradlew test se pone en rojo ANTES de que el secreto llegue a GitHub.
 * (Gradle ejecuta las pruebas con la carpeta del proyecto como directorio de trabajo.)
 */
class SecretosTest {

    @Test
    void elArchivoEnvEstaEnElGitignore() throws IOException {
        List<String> lineas = Files.readAllLines(Path.of(".gitignore"));
        assertTrue(lineas.contains(".env"), ".gitignore debe contener la línea .env");
    }

    @Test
    void laPlantillaEnvExampleExisteParaLosCompaneros() {
        assertTrue(Files.exists(Path.of(".env.example")),
                "Sube .env.example (con valores falsos) para que otros sepan qué variables crear");
    }

    @Test
    void elPerfilPostgresNoTieneContrasenasEscritas() throws IOException {
        String yml = Files.readString(Path.of("src/main/resources/application-postgres.yml"));
        assertTrue(yml.contains("password: ${DB_PASSWORD}"),
                "La contraseña debe venir de ${DB_PASSWORD}, nunca escrita en el YAML");
        assertTrue(yml.contains("username: ${DB_USERNAME}"),
                "El usuario debe venir de ${DB_USERNAME}");
    }
}
