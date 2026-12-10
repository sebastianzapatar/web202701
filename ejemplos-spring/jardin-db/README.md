# jardin-db · API del Jardín con Base de Datos

Continuación de [`jardin-api`](../jardin-api): las flores se guardan en una **base de datos** con **Spring Data JPA**, pertenecen a **jardines** (`@ManyToOne` / `@OneToMany`) y son las favoritas de **abejas** (`@ManyToMany`); entidades y DTOs se convierten con **mappers de MapStruct**; se puede **ordenar y paginar**, y **todos los errores** responden con el mismo formato estándar. Acompaña la presentación **`spring-datos.html`**.

**Contenido:** [1. Qué es](#1-qué-es) · [2. Estructura](#2-estructura) · [3. Ejecutar](#3-ejecutar) · [4. Endpoints](#4-endpoints) · [5. Relaciones](#5-relaciones) · [6. Mappers](#6-mappers-con-mapstruct) · [7. Ordenar y paginar](#7-ordenar-y-paginar) · [8. Manejo de errores](#8-manejo-de-errores) · [9. Contraseñas y .env](#9-contraseñas-y-env) · [10. Pruebas](#10-pruebas)

---

## 1. Qué es

| Paso | Base de datos | Cómo se activa | ¿Sobrevive a un reinicio? |
| :--- | :--- | :--- | :--- |
| **1** | **H2** en memoria (dentro de la app) | Por defecto | ❌ No |
| **2** | **PostgreSQL 18** en Docker | Perfil `postgres` + archivo `.env` | ✅ Sí |

Generado con **[start.spring.io](https://start.spring.io)**: *Gradle - Groovy · Java · Spring Boot 4.2.0 · Jar · Java 25* con **Spring Web**, **Validation**, **DevTools**, **Lombok**, **Spring Data JPA**, **H2 Database** y **PostgreSQL Driver**. Igual que en `jardin-api`, se cambió el *toolchain* por `options.release = 25`. Desde mvnrepository.com se agregaron **SpringDoc** (Swagger UI) y **MapStruct 1.6.3** (con `lombok-mapstruct-binding`).

### Qué cambió respecto a jardin-api

| Tema | jardin-api (memoria) | jardin-db (base de datos) |
| :--- | :--- | :--- |
| Modelo | `Flor` (`record`) | **`Jardin`, `Flor`, `Abeja`** (`@Entity`) relacionadas |
| Repositorio | interfaz + `FlorRepositoryEnMemoria` (~60 líneas) | **solo interfaces** `extends JpaRepository<…, Long>` |
| Servicio | lógica sobre un `Map` | `@Transactional` + *dirty checking* |
| Respuestas | la entidad | DTOs (records) creados por **mappers de MapStruct** |
| Orden y páginas | — | `?sort=` con `Sort` · `?page=&size=` con `Pageable` |
| Errores | `@ResponseStatus` en cada excepción | **`@RestControllerAdvice`** + **`ProblemDetail`** en `error/ManejadorErrores` |
| Configuración | `application.yml` + perfil `dev` | común + perfil **`h2`** + perfil **`postgres`** con `${DB_PASSWORD}` |
| Secretos | — | `.env` (ignorado) + `.env.example` (plantilla) + `compose.yaml` |

---

## 2. Estructura

El código está organizado **por capas** y las pruebas siguen **los mismos paquetes**.

```text
jardin-db/
├── build.gradle · settings.gradle       ← dependencias (Gradle - Groovy)
├── .env.example                         ← plantilla de secretos (SÍ se sube)  → cp .env.example .env
├── .env                                 ← TUS contraseñas (NUNCA se sube: está en .gitignore)
├── .gitignore                           ← .env es la PRIMERA regla
├── Dockerfile · .dockerignore           ← JDK 25 → JRE 25; excluye .env de la imagen
├── compose.yaml                         ← API + PostgreSQL 18; lee .env automáticamente
├── peticiones.http                      ← 36 peticiones en 6 secciones: CRUD · consultas · orden · páginas · errores · relaciones
└── src/
    ├── main/java/com/curso/jardin/
    │   ├── JardinDbApplication.java
    │   ├── modelo/                      ← Jardin (1) ── (*) Flor (*) ── (*) Abeja   (@Entity)
    │   ├── repositorio/                 ← JardinRepository, FlorRepository, AbejaRepository (+ @EntityGraph)
    │   ├── servicio/                    ← JardinService, FlorService, AbejaService: reglas, @Transactional
    │   ├── controlador/                 ← JardinController, FlorController, AbejaController; sin try/catch
    │   ├── dto/                         ← records de entrada (…Request) y salida (…Response, PaginaResponse)
    │   ├── mapper/                      ← FlorMapper, JardinMapper, AbejaMapper (@Mapper de MapStruct)
    │   ├── error/                       ← JardinException (central) + TipoError + subclases + ManejadorErrores
    │   └── config/                      ← SiembraProperties (lee "siembra:") · SembradorJardin
    ├── main/resources/
    │   ├── application.yml              ← común: importa .env, perfil h2, max-page-size, siembra (2 jardines, 8 flores, 3 abejas)
    │   ├── application-h2.yml           ← PASO 1: jdbc:h2:mem:jardin + consola H2 + show-sql
    │   └── application-postgres.yml     ← PASO 2: ${DB_URL} ${DB_USERNAME} ${DB_PASSWORD}
    └── test/java/com/curso/jardin/
        ├── JardinDbApplicationTests     ← arranque y perfil h2
        ├── SecretosTest                 ← falla si .env sale del .gitignore o hay claves en el YAML
        ├── controlador/                 ← FlorControllerTest · JardinYAbejaControllerTest (HTTP completo)
        ├── error/ManejadorErroresTest   ← @WebMvcTest: cada error como ProblemDetail
        ├── mapper/FlorMapperTest        ← MapStruct sin Spring; compara con el mapper manual
        ├── repositorio/                 ← FlorRepositoryTest · RelacionesTest (@DataJpaTest)
        ├── servicio/FlorServiceTest     ← reglas de negocio contra H2
        └── ejemplos/                    ← FlorMapperManual · EntidadVsDtoTest (por qué usar DTOs)
```

---

## 3. Ejecutar

### Paso 1 · H2 (no hay que instalar nada)

```bash
cd ejemplos-spring/jardin-db
./gradlew bootRun                 # Windows: gradlew.bat bootRun
```

- API: http://localhost:8080/api/flores · Swagger UI: http://localhost:8080/swagger-ui.html
- Consola H2: http://localhost:8080/h2-console → **JDBC URL** `jdbc:h2:mem:jardin`, **User** `sa`, **Password** vacío.
- En la consola verás cada SQL que genera Hibernate (`show-sql: true`).

En IntelliJ: **File → Open** → `ejemplos-spring/jardin-db` → abre `JardinDbApplication.java` → ▶ **Run**.

### Paso 2 · PostgreSQL con la API en IntelliJ o Gradle

```bash
cp .env.example .env              # Windows: copy .env.example .env  → edita DB_PASSWORD
docker compose up -d postgres     # solo la BD; deja 8080 libre para la API local
docker compose ps                 # espera a ver STATUS "healthy"
./gradlew bootRun --args='--spring.profiles.active=postgres'
```

En IntelliJ: **Run → Edit Configurations → Active profiles: `postgres`**. Deja el *Working directory* en la carpeta `jardin-db`: ahí se busca `.env`.

### API + PostgreSQL con Docker Compose

Desde `ejemplos-spring/jardin-db`:

```bash
cp .env.example .env              # solo si aún no existe; edita DB_PASSWORD
docker compose up --build -d      # compila el JAR e inicia ambos servicios
docker compose ps
docker compose logs -f api        # Ctrl+C deja los contenedores funcionando
```

Abre http://localhost:8080/api/flores o http://localhost:8080/swagger-ui.html. Docker compila el proyecto: no necesitas Java ni Gradle instalados en tu equipo. Si 8080 está ocupado, cambia `API_PORT=8081` en `.env` y vuelve a ejecutar `docker compose up --build -d`; entonces abre http://localhost:8081/api/flores. El puerto interno de la API sigue siendo 8080.

El servicio `api` activa **`SPRING_PROFILES_ACTIVE=postgres`**, recibe `DB_USERNAME` y `DB_PASSWORD` desde Compose y usa **`jdbc:postgresql://postgres:5432/jardin`**. `postgres` es el nombre del servicio en la red de Compose; `localhost` dentro de la API apunta a ese contenedor. La `DB_URL` del `.env` conserva `localhost` para IntelliJ/Gradle; Compose establece explícitamente la URL interna para la API en Docker.

`depends_on` con `condition: service_healthy` espera al `healthcheck` de PostgreSQL antes de iniciar la API. El volumen `jardin-datos` conserva la BD. El `.env` queda fuera del contexto de compilación y de la imagen gracias a `.dockerignore`; Compose pasa las credenciales mediante `environment`. Referencia: [orden de arranque en Compose](https://docs.docker.com/compose/how-tos/startup-order/).

### La misma imagen con H2

```bash
docker build -t jardin-db:local .
docker run --rm -p 8080:8080 -e SPRING_PROFILES_ACTIVE=h2 jardin-db:local
```

No necesita `.env` ni PostgreSQL. Al detener el contenedor se pierde la base H2 en memoria. Para apagar los servicios de Compose, usa `docker compose down` (conserva los datos de PostgreSQL).

> **¿Sin Docker?** Instala PostgreSQL (postgresql.org/download o `brew install postgresql@18`) y crea la base de datos con los valores de tu `.env`:
> ```sql
> CREATE USER jardin WITH PASSWORD 'tu-contraseña';
> CREATE DATABASE jardin OWNER jardin;
> ```

**Comprueba que persiste:** crea una flor, reinicia la app y lista de nuevo; en la consola verás `La base de datos ya tiene 2 jardines: no se siembra nada`.

> **¿Cambiaron las entidades?** `ddl-auto: update` no puede agregar una columna `NOT NULL` (como `jardin_id`) a una tabla con datos. En desarrollo borra el volumen y vuelve a sembrar: `docker compose down -v`. En producción se usan migraciones (Flyway).

```bash
docker exec -it jardin-postgres psql -U jardin -d jardin -c 'SELECT * FROM flores;'
docker compose down               # detener (conserva los datos)
docker compose down -v            # detener y BORRAR los datos
```

> Si el puerto 8080 está ocupado: `./gradlew bootRun --args='--server.port=8081'`.

### Perfiles: importancia, elección y activación

Un perfil agrupa configuración para ejecutar **el mismo código** de distintas maneras. Aquí permite aprender y probar con H2 sin servicios externos, y usar PostgreSQL con persistencia. Evita cambiar manualmente el YAML común y reconstruir el JAR o la imagen al cambiar de base de datos.

| Archivo | Cuándo se carga | Qué aporta |
| :--- | :--- | :--- |
| `application.yml` | Siempre | Puerto, siembra, configuración común y `spring.profiles.default: h2` |
| `application-h2.yml` | Perfil `h2` (también por defecto sin perfiles activos) | H2 en memoria, consola H2, SQL visible, `create-drop` |
| `application-postgres.yml` | Perfil `postgres` explícito | JDBC con `${DB_URL}`, credenciales externas y `ddl-auto: update` |

```bash
# Gradle
./gradlew bootRun --args='--spring.profiles.active=postgres'
# JAR (después de ./gradlew bootJar)
java -jar build/libs/jardin-db-0.0.1-SNAPSHOT.jar --spring.profiles.active=postgres
# Variable de entorno (macOS/Linux)
SPRING_PROFILES_ACTIVE=postgres java -jar build/libs/jardin-db-0.0.1-SNAPSHOT.jar
```

En IntelliJ se usa **Active profiles**; en Docker, `-e SPRING_PROFILES_ACTIVE=h2` o el `SPRING_PROFILES_ACTIVE: postgres` del Compose. Comprueba el perfil elegido en el log de arranque; si no indicas ninguno, el mensaje informa el perfil por defecto `h2`.

Para los valores usados aquí, los argumentos del programa tienen prioridad sobre las variables de entorno; estas pueden sobrescribir las propiedades YAML. El YAML del perfil sobrescribe las propiedades comunes. Las listas se reemplazan, no se concatenan. Mantén `spring.profiles.active` y `spring.profiles.default` fuera de los YAML específicos de un perfil. Elige **un solo perfil de base de datos**: `h2,postgres` define propiedades incompatibles. Los perfiles de Spring y `profiles:` de Docker Compose son mecanismos distintos.

`postgres` es un ejemplo de clase: **no equivale a un despliegue de producción**, pues usa `ddl-auto: update` y datos de ejemplo. En producción se definen ajustes propios y migraciones versionadas. Los secretos siguen siendo externos al perfil. Referencia: [perfiles de Spring Boot](https://docs.spring.io/spring-boot/reference/features/profiles.html).

---

## 4. Endpoints

Datos iniciales (bloque `siembra` de `application.yml`): **Jardín Botánico** (1) con Girasol, Lavanda, Rosa, Orquídea y Tulipán; **Huerta Escolar** (2) con Diente de león, Jazmín y Hortensia; abejas **Melisa** (Girasol, Lavanda, Jazmín), **Zumbo** (Girasol, Rosa) y **Polen** (Hortensia).

| Método | Ruta | Qué hace | Respuesta |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/flores?color=&sort=` | Lista (filtro y orden opcionales) | `200` / `400` |
| `GET` | `/api/flores/pagina?color=&page=&size=&sort=` | Una página | `200` / `400` |
| `GET` | `/api/flores/{id}` | Una flor | `200` / `404` |
| `POST` | `/api/flores` | Crea (`INSERT`) | `201` / `400` / `409` |
| `PUT` | `/api/flores/{id}` | Reemplaza (`UPDATE`) | `200` / `400` / `404` / `409` |
| `DELETE` | `/api/flores/{id}` | Elimina | `204` / `404` |
| `POST` | `/api/flores/{id}/visitas` | La abeja consume néctar `{"ml": 5}` | `200` / `404` / `409` |
| `GET` | `/api/flores/con-nectar?min=10` | Consulta derivada (orden fijo) | `200` |
| `GET` | `/api/flores/nectar-total` | Consulta `@Query` (JPQL) | `200` |
| `GET` | `/api/flores/{id}/abejas` | Abejas que la prefieren (N:M, lado inverso) | `200` / `404` |
| `GET` | `/api/jardines` | Jardines con `cantidadFlores` | `200` |
| `GET` | `/api/jardines/{id}` | Un jardín con sus flores (1:N) | `200` / `404` |
| `GET` | `/api/jardines/{id}/flores?sort=` | Flores del jardín (`findByJardinId`) | `200` / `404` |
| `POST` | `/api/jardines` | Crea un jardín | `201` / `400` |
| `GET` | `/api/abejas` · `/api/abejas/{id}` | Abejas con sus favoritas (N:M, lado dueño) | `200` / `404` |
| `POST` | `/api/abejas` | Crea una abeja | `201` / `400` |
| `PUT` | `/api/abejas/{id}/favoritas/{florId}` | Agrega favorita (`INSERT` en la tabla intermedia) | `200` / `404` |
| `DELETE` | `/api/abejas/{id}/favoritas/{florId}` | Quita favorita (`DELETE` en la tabla intermedia) | `200` / `404` |

Crear o actualizar una flor exige `jardinId`: `{"nombre":"Margarita","color":"blanco","nectarMl":15,"jardinId":2}`.

---

## 5. Relaciones

```text
  Jardin 1 ──────── 0..* Flor 0..* ──────── 0..* Abeja
   flores    jardin              abejas  floresFavoritas
```

| Relación | Lado dueño (tiene la FK) | Lado inverso (`mappedBy`) | En la base de datos |
| :--- | :--- | :--- | :--- |
| Jardin 1 ── * Flor | `Flor.jardin` · `@ManyToOne(fetch = LAZY) @JoinColumn(name = "jardin_id")` | `Jardin.flores` · `@OneToMany(mappedBy = "jardin", cascade = PERSIST)` | columna `flores.jardin_id` |
| Abeja * ── * Flor | `Abeja.floresFavoritas` · `@ManyToMany @JoinTable(name = "abeja_flor_favorita")` | `Flor.abejas` · `@ManyToMany(mappedBy = "floresFavoritas")` | tabla `abeja_flor_favorita (abeja_id, flor_id)` |

- **Métodos de ayuda** (`jardin.plantar(flor)`, `abeja.agregarFavorita(flor)`) actualizan los dos lados; Hibernate solo guarda lo que dice el lado dueño.
- **`cascade = PERSIST`** (no `ALL` + `orphanRemoval`): una flor puede mudarse de jardín sin borrarse.
- **N+1:** `@EntityGraph(attributePaths = "jardin")` trae el jardín en la misma consulta (medido: 1 consulta en vez de 3 en `GET /api/flores`).
- **Consultas que atraviesan relaciones:** `findByJardinId`, `findByFloresFavoritasIdOrderByIdAsc`.
- **Borrar una flor** primero la quita de las abejas (tabla intermedia) y de la lista de su jardín.

---

## 6. Mappers con MapStruct

| Mapper | Convierte | Detalle |
| :--- | :--- | :--- |
| `FlorMapper` | `Flor` ↔ `FlorRequest` / `FlorResponse` / `FlorResumenResponse` | "aplana" `jardin.id` → `jardinId` y `jardin.nombre` → `jardinNombre`; `actualizar(request, @MappingTarget flor)` |
| `JardinMapper` | `Jardin` ↔ `JardinRequest` / `JardinResponse` / `JardinResumenResponse` | `uses = FlorMapper.class`; `cantidadFlores` con `expression` |
| `AbejaMapper` | `Abeja` ↔ `AbejaRequest` / `AbejaResponse` / `AbejaResumenResponse` | `Set<Flor>` → `List<FlorResumenResponse>` |

- Todos con `componentModel = SPRING` (se inyectan) y `unmappedTargetPolicy = ERROR` (si falta un campo, **no compila**: `Unmapped target property: "jardinNombre"`).
- El código generado queda en `build/generated/sources/annotationProcessor/java/main/com/curso/jardin/mapper/`.
- `src/test/.../ejemplos/FlorMapperManual` es el mismo mapper escrito a mano; `FlorMapperTest` comprueba que ambos producen lo mismo.
- **¿Por qué DTOs?** `ejemplos/EntidadVsDtoTest` convierte la entidad a JSON y falla con `Document nesting depth (501) exceeds the maximum allowed (500…)` (ciclo flor → jardín → flores → …).

---

## 7. Ordenar y paginar

| URL | Resultado |
| :--- | :--- |
| `/api/flores?sort=nectarMl,desc` | todas, de más a menos néctar |
| `/api/flores?sort=color&sort=nombre` | por color y, dentro de cada color, por nombre |
| `/api/flores/pagina` | página 0, 5 flores, por id (`@PageableDefault(size = 5, sort = "id")`) |
| `/api/flores/pagina?page=1&size=3&sort=nectarMl,desc&sort=id` | segunda página de 3, con desempate por id |
| `/api/flores/pagina?size=100000` | máximo 50 (`spring.data.web.pageable.max-page-size`) |

Respuesta paginada (`dto/PaginaResponse`):

```json
{"contenido":[{"id":7,"nombre":"Jazmín","color":"blanco","nectarMl":18}, …],
 "pagina":1,"tamano":3,"totalElementos":8,"totalPaginas":3,"ultima":false,"orden":"nectarMl: DESC"}
```

Las páginas empiezan en **0**. Para páginas estables, desempata siempre con un campo único (`&sort=id`).

---

## 8. Manejo de errores

Todas nuestras excepciones heredan de la **excepción central** `error/JardinException` (abstracta: `tipo`, `titulo`, `codigo`). Las atiende **un solo** `@ExceptionHandler(JardinException.class)` en **`error/ManejadorErrores`** (`@RestControllerAdvice` que `extends ResponseEntityExceptionHandler`), que traduce el `TipoError` a HTTP con un `switch`. Todos los errores responden con **`ProblemDetail`** (RFC 9457, `Content-Type: application/problem+json`):

```json
{"title":"Flor no encontrada","status":404,"detail":"No existe una flor con id 99","codigo":"FLOR_NO_ENCONTRADA"}
```

```text
RuntimeException
 └── JardinException (abstracta, la CENTRAL)          ← UN @ExceptionHandler para toda la familia
      ├── RecursoNoEncontradoException (abstracta)     NO_ENCONTRADO → 404
      │    ├── FlorNoEncontradaException · JardinNoEncontradoException · AbejaNoEncontradaException
      ├── NectarInsuficienteException                  CONFLICTO → 409
      └── NombreDuplicadoException                     CONFLICTO → 409
```

| Situación | Excepción | HTTP | `codigo` |
| :--- | :--- | :--- | :--- |
| Flor, jardín o abeja inexistente | subclases de `RecursoNoEncontradoException` ★ | 404 | `FLOR_NO_ENCONTRADA` · `JARDIN_NO_ENCONTRADO` · `ABEJA_NO_ENCONTRADA` |
| Falta néctar | `NectarInsuficienteException` ★ | 409 | `NECTAR_INSUFICIENTE` |
| Nombre repetido | `NombreDuplicadoException` ★ | 409 | `NOMBRE_DUPLICADO` |
| Restricción de la BD (`UNIQUE`) | `DataIntegrityViolationException` | 409 | `CONFLICTO_DE_DATOS` |
| Campos inválidos (`@Valid`, + `"errores": {campo: mensaje}`) | `MethodArgumentNotValidException` | 400 | `DATOS_INVALIDOS` |
| JSON mal escrito | `HttpMessageNotReadableException` | 400 | `JSON_MAL_FORMADO` |
| `/api/flores/abc` | `MethodArgumentTypeMismatchException` | 400 | `PARAMETRO_INVALIDO` |
| `?sort=precio` | `PropertyReferenceException` | 400 | `ORDEN_INVALIDO` |
| `PATCH` (no soportado) | `HttpRequestMethodNotSupportedException` | 405 | — (lo responde la superclase de Spring) |
| Cualquier otro fallo | `Exception` | 500 | `ERROR_INTERNO` |

★ = familia `JardinException`: una excepción nueva solo necesita `extends JardinException`; el manejador no cambia.

Reglas: el **servicio** lanza excepciones y no sabe nada de HTTP; el **controlador** no usa `try/catch`; gana el `@ExceptionHandler` del **tipo más específico**; los 409 y 500 **nunca** muestran SQL ni trazas (se registran en el log).

---

## 9. Contraseñas y .env

`application-postgres.yml` **no tiene ninguna contraseña escrita**:

```yaml
spring:
  datasource:
    url: ${DB_URL:jdbc:postgresql://localhost:5432/jardin}
    username: ${DB_USERNAME}
    password: ${DB_PASSWORD}
```

Spring llena cada `${...}` buscando, en este orden (gana el primero):

1. Argumentos de línea de comandos: `--spring.datasource.password=...`
2. **Variables de entorno** del sistema: `DB_PASSWORD=...` ← así se configura en producción
3. El archivo **`.env`** (importado con `spring.config.import: optional:file:.env[.properties]`) ← solo en tu equipo
4. El valor por defecto después de `:` → `${DB_URL:valor}`

Si falta `.env`, la app no arranca y el error muestra el texto sin reemplazar: `password authentication failed for user "${DB_USERNAME}"`. **Ver `${...}` literal en un error = falta la variable.**

### ¿Por qué `.env` NUNCA se sube a GitHub?

- Lo que entra a un commit queda en el **historial para siempre**, aunque después borres el archivo.
- Hay **bots que revisan los repositorios públicos** buscando contraseñas y claves de API.
- Un repositorio privado hoy puede ser público (o tener otro colaborador, o un *fork*) mañana.
- Cada persona y cada ambiente (tu equipo, pruebas, producción) tiene **sus propias** contraseñas.

**Si ya lo subiste:** (1) **cambia la contraseña** de inmediato: es lo único que de verdad te protege; (2) sácalo con `git rm --cached .env`, agrégalo al `.gitignore` y haz commit; (3) para borrarlo también del historial usa `git filter-repo` o BFG y fuerza el *push*.

---

## 10. Pruebas

```bash
./gradlew test                    # 66 pruebas, todas sobre H2 (no necesitan .env ni Docker)
```

| Clase | Capa · anotación | Pruebas |
| :--- | :--- | :--- |
| `repositorio/FlorRepositoryTest` | consultas · `@DataJpaTest` | 8 |
| `repositorio/RelacionesTest` | `@OneToMany`, `@ManyToOne`, `@ManyToMany` · `@DataJpaTest` | 8 |
| `servicio/FlorServiceTest` | reglas de negocio · `@DataJpaTest` + `@Import` | 9 |
| `mapper/FlorMapperTest` | MapStruct sin Spring | 5 |
| `controlador/FlorControllerTest` | HTTP: JSON, orden y paginación · `@SpringBootTest` + MockMvc | 11 |
| `controlador/JardinYAbejaControllerTest` | relaciones por HTTP · `@SpringBootTest` + MockMvc | 10 |
| `error/ManejadorErroresTest` | errores · `@WebMvcTest` + `@MockitoBean` | 8 |
| `ejemplos/EntidadVsDtoTest` | por qué usar DTOs | 2 |
| `JardinDbApplicationTests` | arranque y siembra | 2 |
| `SecretosTest` | `.env` fuera de Git, sin claves en el YAML | 3 |
