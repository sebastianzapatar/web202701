package com.curso.jardin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

/**
 * Punto de entrada de la API del Jardín CON BASE DE DATOS.
 *
 * Es la continuación de jardin-api: las mismas rutas, el mismo JSON y las mismas reglas,
 * pero ahora las flores se guardan en una BASE DE DATOS y sobreviven a los reinicios.
 *
 *   Perfil "h2"        (por defecto) → base de datos H2 en memoria, cero instalación.
 *   Perfil "postgres"                → PostgreSQL real; usuario y contraseña desde .env
 *
 * Al ver spring-boot-starter-data-jpa en build.gradle, Spring Boot configura solo:
 *   - un DataSource (pool de conexiones HikariCP) con los datos de spring.datasource.*
 *   - Hibernate, que convierte las clases @Entity en tablas
 *   - los repositorios: crea la implementación de cada interfaz que extiende JpaRepository
 */
@SpringBootApplication
@ConfigurationPropertiesScan
public class JardinDbApplication {

    public static void main(String[] args) {
        SpringApplication.run(JardinDbApplication.class, args);
    }
}
