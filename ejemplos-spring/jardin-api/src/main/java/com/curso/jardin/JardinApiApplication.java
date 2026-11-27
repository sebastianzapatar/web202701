package com.curso.jardin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

/**
 * Punto de entrada de la API REST del Jardín.
 *
 * Analogía de la clase:
 *   - La ABEJA es el CLIENTE (navegador, Postman, curl, una app móvil...).
 *   - El JARDÍN es esta API: expone FLORES (recursos) en http://localhost:8080/api/flores
 *   - El NÉCTAR son los DATOS (JSON) que la abeja consume.
 *
 * @SpringBootApplication combina tres anotaciones:
 *   1. @Configuration            → esta clase puede declarar beans (objetos administrados por Spring).
 *   2. @EnableAutoConfiguration  → Spring Boot configura solo lo que detecta en build.gradle
 *                                  (vio spring-boot-starter-webmvc → arranca Tomcat en el puerto 8080).
 *   3. @ComponentScan            → busca @RestController, @Service, @Repository... en este paquete
 *                                  (com.curso.jardin) y en sus subpaquetes, y crea UN objeto de cada uno.
 *
 * @ConfigurationPropertiesScan busca records/clases con @ConfigurationProperties
 * (config/JardinProperties) y los llena con los valores de application.yml.
 */
@SpringBootApplication
@ConfigurationPropertiesScan
public class JardinApiApplication {

    public static void main(String[] args) {
        // Igual que en cualquier programa Java: todo empieza en main().
        // SpringApplication.run(...) crea el "contenedor" de Spring (ApplicationContext),
        // instancia nuestras clases, inyecta sus dependencias y levanta el servidor web embebido.
        SpringApplication.run(JardinApiApplication.class, args);
    }
}
