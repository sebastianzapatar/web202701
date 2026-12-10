# Ejemplos Spring Boot · API REST del Jardín

| Proyecto | Presentación | Datos |
| :--- | :--- | :--- |
| [`jardin-api`](jardin-api) | `spring-boot.html` | En memoria (`ConcurrentHashMap`) — este README |
| [`jardin-db`](jardin-db/README.md) | `spring-datos.html` | **Spring Data JPA**: H2 → PostgreSQL, relaciones (`@ManyToOne`, `@OneToMany`, `@ManyToMany`), mappers con MapStruct, orden y paginación, errores con `ProblemDetail`, contraseñas en `.env` |

---

## jardin-api (en memoria)

Proyecto que acompaña la presentación **`spring-boot.html`**. Es una API REST pequeña, **sin base de datos** (los datos viven en un `ConcurrentHashMap` en la RAM), construida con la analogía de la clase:

| Analogía | En la API |
| :--- | :--- |
| 🐝 La **abeja** | El **cliente**: navegador, Postman, `curl`, una app móvil… |
| 🌻 Las **flores** | Los **recursos**: `/api/flores`, `/api/flores/1` |
| 🍯 El **néctar** | Los **datos** que viajan en **JSON** |
| 🌳 El **jardín** | El **servidor** Spring Boot en `http://localhost:8080` |

Generado con **[start.spring.io](https://start.spring.io)**: *Gradle - Groovy · Java · Spring Boot 4.2.0 · Jar · Java 25* con las dependencias **Spring Web**, **Validation**, **Spring Boot DevTools** y **Lombok**. Se agregó a mano, desde **[mvnrepository.com](https://mvnrepository.com/artifact/org.springdoc/springdoc-openapi-starter-webmvc-ui)** (pestaña *Gradle (Short)*), `springdoc-openapi-starter-webmvc-ui:3.2.1` (Swagger UI).

> **Cambio respecto a lo que genera Initializr:** en `build.gradle` se reemplazó `java { toolchain { languageVersion = JavaLanguageVersion.of(25) } }` por `options.release = 25`. El *toolchain* exige tener instalado exactamente el JDK 25; con `release` el proyecto compila para Java 25 usando el JDK que tengas (25 o 26).

## Dependencias

| Dependencia | Configuración | Para qué |
| :--- | :--- | :--- |
| `spring-boot-starter-webmvc` (Spring Web) | `implementation` | `@RestController`, JSON con Jackson y Tomcat embebido |
| `spring-boot-starter-validation` (Validation) | `implementation` | `@NotBlank`, `@PositiveOrZero`, `@Valid` → `400` |
| `spring-boot-devtools` (DevTools) | `developmentOnly` | Reinicio automático al recompilar |
| `lombok` (Lombok) | `compileOnly` + `annotationProcessor` | `@RequiredArgsConstructor` (inyección) y `@Slf4j` (logs) en `FlorService` y `FlorController` |
| `org.springdoc:springdoc-openapi-starter-webmvc-ui:3.2.1` | `implementation` | Swagger UI en `/swagger-ui.html` |
| `spring-boot-starter-webmvc-test`, `spring-boot-starter-validation-test` | `testImplementation` | JUnit 6, AssertJ, Mockito |
| `junit-platform-launcher` | `testRuntimeOnly` | Ejecutar las pruebas con `./gradlew test` |

## Estructura (por capas)

```text
jardin-api/
├── build.gradle · settings.gradle       ← dependencias (Gradle - Groovy)
├── gradlew / gradlew.bat · gradle/wrapper/ ← Gradle Wrapper (no necesitas instalar Gradle)
├── Dockerfile · .dockerignore           ← compila con JDK 25; ejecuta con JRE 25 sin copiar .env
├── compose.yaml                         ← inicia la API en memoria; puerto y perfil configurables
├── peticiones.http                      ← peticiones de prueba para IntelliJ IDEA
└── src/
    ├── main/java/com/curso/jardin/
    │   ├── JardinApiApplication.java    ← main + @SpringBootApplication
    │   ├── controlador/FlorController   ← @RestController: rutas HTTP → métodos Java
    │   ├── servicio/FlorService         ← @Service: reglas de negocio
    │   ├── repositorio/FlorRepository   ← interfaz (contrato)
    │   ├── repositorio/FlorRepositoryEnMemoria ← @Repository: Map en memoria
    │   ├── modelo/Flor                  ← record del dominio
    │   ├── dto/FlorRequest, VisitaRequest ← lo que envía el cliente (+ validaciones)
    │   ├── config/JardinProperties      ← record con @ConfigurationProperties (lee jardin.* del YAML)
    │   └── excepcion/                   ← manejo CENTRAL de errores:
    │       ├── JardinException          ←   la excepción central (abstracta): tipo · titulo · codigo
    │       ├── TipoError                ←   NO_ENCONTRADO · CONFLICTO · SOLICITUD_INVALIDA
    │       ├── FlorNoEncontradaException, NectarInsuficienteException ← sus hijas (404 y 409)
    │       └── ManejadorErrores         ←   @RestControllerAdvice: TODAS las excepciones → ProblemDetail
    ├── main/resources/application.yml      ← configuración: puerto, errores, logs y flores iniciales
    ├── main/resources/application-dev.yml  ← perfil dev: logs DEBUG y 5 flores iniciales
    └── test/java/com/curso/jardin/
        ├── servicio/FlorServiceTest     ← pruebas unitarias de las reglas de negocio
        ├── excepcion/ManejadorErroresTest ← @WebMvcTest: cada error como ProblemDetail con "codigo"
        └── ejemplos/                    ← ejemplos ejecutables de la presentación (Módulo 5)
            ├── FlorRequestClasica       ← el DTO escrito como clase a mano (~50 líneas)
            ├── Abeja                    ← clase mutable con Lombok: @Data, @Builder...
            └── RecordYLombokTest        ← 7 pruebas que comparan record, clase y Lombok
```

## Endpoints

| Método | Ruta | Qué hace | Respuesta |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/flores` | Lista todas las flores | `200 OK` |
| `GET` | `/api/flores/{id}` | Una flor | `200` / `404` |
| `POST` | `/api/flores` | Crea una flor | `201 Created` + `Location` / `400` |
| `PUT` | `/api/flores/{id}` | Reemplaza una flor | `200` / `400` / `404` |
| `DELETE` | `/api/flores/{id}` | Elimina una flor | `204 No Content` / `404` |
| `POST` | `/api/flores/{id}/visitas` | La abeja consume néctar `{"ml": 5}` | `200` / `404` / `409 Conflict` |

## Cómo ejecutarlo

### En IntelliJ IDEA
1. **File → Open** → selecciona la carpeta `ejemplos-spring/jardin-api` (la que tiene `build.gradle`).
2. Espera a que IntelliJ descargue Gradle y las dependencias (barra inferior). Verifica que el SDK y *Settings → Build Tools → Gradle → Gradle JVM* sean **JDK 25 o 26**.
3. Abre `JardinApiApplication.java` y pulsa ▶ **Run**. En la consola verás `Tomcat started on port 8080`.
4. Abre `peticiones.http` y ejecuta cada petición con el ▶ verde, o entra a **http://localhost:8080/swagger-ui.html**.

### En la terminal
```bash
cd ejemplos-spring/jardin-api
./gradlew bootRun            # Windows: gradlew.bat bootRun
./gradlew test               # ejecuta las 20 pruebas
./gradlew bootJar            # genera build/libs/jardin-api-0.0.1-SNAPSHOT.jar
```

### Con Docker Compose

Desde `ejemplos-spring/jardin-api` (solo necesitas Docker, sin instalar Java ni Gradle):

```bash
docker compose up --build -d      # compila el JAR e inicia la API en memoria
docker compose ps
docker compose logs -f api        # Ctrl+C sale de los logs; la API sigue funcionando
docker compose down              # detiene y elimina el contenedor
```

Mientras está en marcha, abre http://localhost:8080/api/flores o http://localhost:8080/swagger-ui.html. No requiere `.env`, base de datos ni volumen. Al reiniciar la API se pierden los cambios y vuelven las flores iniciales.

El puerto publicado se configura con `API_PORT` y el perfil de Spring con `SPRING_PROFILES_ACTIVE`. Por ejemplo, en macOS/Linux, para ejecutar esta API junto a `jardin-db` (que usa 8080):

```bash
API_PORT=8081 SPRING_PROFILES_ACTIVE=dev docker compose up --build -d
```

En PowerShell: `$env:API_PORT='8081'; $env:SPRING_PROFILES_ACTIVE='dev'; docker compose up --build -d`. También puedes definir `API_PORT=8081` y `SPRING_PROFILES_ACTIVE=dev` en un archivo `.env` de `jardin-api`: Compose lo lee automáticamente. En ese caso, abre http://localhost:8081/api/flores; con `dev` verás cinco flores.

### Con Docker sin Compose

Desde `ejemplos-spring/jardin-api` (solo necesitas Docker, sin instalar Java ni Gradle):

```bash
docker build -t jardin-api:local .
docker run --rm -p 8080:8080 jardin-api:local
# Ctrl+C detiene la app. Para probar el perfil dev, ejecuta en su lugar:
docker run --rm -p 8080:8080 -e SPRING_PROFILES_ACTIVE=dev jardin-api:local
```

Abre http://localhost:8080/api/flores o http://localhost:8080/swagger-ui.html. El `Dockerfile` usa dos etapas: compila con **JDK 25 + Gradle Wrapper** y copia únicamente el JAR a **JRE 25**, ejecutándolo como usuario sin privilegios. `.dockerignore` excluye `.env`, compilaciones locales y archivos del IDE. `EXPOSE 8080` documenta el puerto; `-p 8080:8080` lo publica en tu equipo. Los datos siguen en memoria y se pierden al detener el contenedor. Compose construye esta misma imagen.

### Ver los logs (`@Slf4j`)
`FlorService` registra cada visita con `log.info`, los rechazos con `log.warn` y las búsquedas con `log.debug`. Por defecto solo se ven INFO, WARN y ERROR. Para ver también los DEBUG, activa el perfil **dev** (`application-dev.yml`):

```bash
./gradlew bootRun --args='--spring.profiles.active=dev'
# IntelliJ: Run → Edit Configurations → Active profiles: dev
```

### Configuración (`application.yml`)
Todo lo que puede cambiar sin recompilar vive en `src/main/resources/application.yml`: nombre de la app, puerto, formato de errores, niveles de log y las **flores iniciales** del jardín (`jardin.flores-iniciales`), que lee el record `config/JardinProperties`. El perfil `dev` sobrescribe los logs y siembra 5 flores en lugar de 3.

### Perfiles: por qué y cómo usarlos

Los perfiles permiten ejecutar **el mismo JAR o imagen** con configuraciones distintas: logs detallados y datos de ejemplo al desarrollar; otras conexiones o niveles de log al desplegar. Evitan editar el YAML común en cada cambio de entorno y reducen errores al compartir el proyecto.

En este proyecto, `application.yml` es la base (3 flores, INFO) y `application-dev.yml` aplica los cambios de `dev` (5 flores, DEBUG). Las propiedades que no se redefinen se conservan; las listas se **reemplazan completas**, por eso `dev` enumera las cinco flores.

```bash
# Gradle
./gradlew bootRun --args='--spring.profiles.active=dev'
# El JAR generado por bootJar (JDK/JRE 25 o superior)
java -jar build/libs/jardin-api-0.0.1-SNAPSHOT.jar --spring.profiles.active=dev
# O variable de entorno, en macOS/Linux
SPRING_PROFILES_ACTIVE=dev java -jar build/libs/jardin-api-0.0.1-SNAPSHOT.jar
```

En IntelliJ: **Run → Edit Configurations → Active profiles: `dev`**. En Docker: `-e SPRING_PROFILES_ACTIVE=dev`. Comprueba en el log que aparece `profile is active: "dev"`; la API devolverá 5 flores. `dev` y `prod` son nombres elegidos por el equipo: este proyecto incluye `dev`; un perfil `prod` requeriría definir sus ajustes. Un perfil tampoco guarda secretos: las credenciales deben llegar por variables de entorno u otra fuente externa.

Spring también permite seleccionar componentes con `@Profile("dev")` sobre un `@Component` o `@Configuration`; no es necesario para cambiar los valores YAML de estos ejemplos. Consulta la [documentación oficial de perfiles](https://docs.spring.io/spring-boot/reference/features/profiles.html).

### Manejo central de errores

Ninguna excepción lleva `@ResponseStatus`. Todas heredan de la **excepción central** `JardinException` (con un `TipoError`, un título y un código) y las atiende **un solo** `@ExceptionHandler` en `excepcion/ManejadorErrores` (`@RestControllerAdvice`). Todos los errores salen con el mismo formato `ProblemDetail` (`application/problem+json`):

```json
{"title":"Flor no encontrada","status":404,"detail":"No existe una flor con id 99","codigo":"FLOR_NO_ENCONTRADA"}
```

| Situación | `codigo` | HTTP |
| :--- | :--- | :--- |
| Flor inexistente | `FLOR_NO_ENCONTRADA` | 404 |
| Más néctar del disponible | `NECTAR_INSUFICIENTE` | 409 |
| `@Valid` falló (+ `"errores": {campo: mensaje}`) | `DATOS_INVALIDOS` | 400 |
| JSON mal escrito | `JSON_MAL_FORMADO` | 400 |
| `/api/flores/abc` | `PARAMETRO_INVALIDO` | 400 |
| Cualquier error inesperado (la traza queda solo en el log) | `ERROR_INTERNO` | 500 |

Para una regla nueva basta con crear `class MiException extends JardinException` con su `TipoError`: el manejador ya la atiende.

### Probar con curl
```bash
curl http://localhost:8080/api/flores
curl http://localhost:8080/api/flores/1
curl -X POST http://localhost:8080/api/flores \
     -H "Content-Type: application/json" \
     -d '{"nombre":"Margarita","color":"blanco","nectarMl":15}'
curl -X POST http://localhost:8080/api/flores/1/visitas \
     -H "Content-Type: application/json" -d '{"ml":5}'
curl -X DELETE http://localhost:8080/api/flores/2
```

> **Recuerda:** los datos están en memoria. Al reiniciar la aplicación el jardín vuelve a tener solo las flores de `application.yml`: Girasol (30 ml), Lavanda (8 ml) y Rosa (20 ml). En [`jardin-db`](jardin-db/README.md) cambiamos `FlorRepositoryEnMemoria` por una base de datos con Spring Data JPA (mismas rutas y mismo JSON) y reemplazamos los `@ResponseStatus` por un manejador global de errores.
