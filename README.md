# Cómo Programar en Java 26 · Guía Interactiva (Capítulos 1–10 + Funcional)

Presentación web interactiva y repositorio de ejemplos ejecutables en **Java 26** para **IntelliJ IDEA**, basados en *Cómo programar en Java* (Paul J. Deitel & Harvey M. Deitel, 7ª edición) y actualizados con sintaxis moderna, diagramas de clases UML, **Maven/Gradle** (preparación para Spring Boot) y **Programación Funcional**.

---

## Características principales

- **95 diapositivas en Reveal.js** con navegación bidimensional:
  - `←` / `→` para cambiar de capítulo.
  - `↑` / `↓` para profundizar en los temas de cada capítulo.
  - `M` (o botón **Índice**) para saltar directamente a cualquier capítulo.
- **3 laboratorios interactivos integrados en el navegador:**
  1. **Cap. 6:** Pila de Llamadas (*Call Stack* LIFO) y simulador de frecuencias de dados (`1 + nextInt(6)`).
  2. **Cap. 10:** Despacho polimórfico paso a paso en `PorPagar[]` con `instanceof` y bono del 10%.
  3. **Cap. 11:** Simulador en vivo de *Pipeline* de **Streams** (`filter`, `map`, `sorted`) con código Java 26 generado al instante.
- **Diagramas de clases UML (SVG):** `LibroCalificaciones`, `Cuenta`, `PaqueteDeCartas` ◆→ `Carta`, `Empleado` ◆→ `Fecha`, jerarquía `EmpleadoPorComision`, `PorPagar` + `Factura` + `Empleado` y jerarquía sellada `Pago` (`record` + `sealed interface`).
- **Ejemplos Java 26 comentados línea por línea** listos para abrir y ejecutar en **IntelliJ IDEA** dentro de `ejemplos-java/`.
- **Diseño adaptable** para proyector/escritorio, dispositivos móviles y modo *offline* de respaldo.

---

## Contenido del curso

| Módulo | Tema | Código en IntelliJ (`ejemplos-java/src/`) |
| :--- | :--- | :--- |
| **Quiz** | **Quiz Diagnóstico Inicial (6 preguntas):** JVM, memoria, POO, polimorfismo, excepciones y `record` (Autoevaluación / Proyector) | Interactivo en `index.html` |
| **Cap. 01** | Introducción, **IntelliJ IDEA + JDK 26**, **Maven y Gradle (Spring Boot)**, 5 fases JVM y POO | `cap01_intro_java26/` |
| **Cap. 02** | Aplicaciones en Java: `print`/`printf`, `Scanner`, memoria RAM, aritmética e `if` | `cap02_aplicaciones/` |
| **Cap. 03** | Clases y objetos, encapsulamiento (`private`, `set`/`get`), constructores, `Cuenta` y UML | `cap03_clases_objetos/` |
| **Cap. 04** | Instrucciones de control I: `if`/`else`, `?:`, `while` (contador y centinela), `++`/`--`, tipos primitivos | `cap04_control_parte1/` |
| **Cap. 05** | Instrucciones de control II: `for`, interés compuesto, `do...while`, `switch` clásico y **moderno (`->`, `yield`, `null`, `when`)**, `break`/`continue`, lógicos | `cap05_control_parte2/` |
| **Cap. 06** | Métodos: `static`, `Math`, *Call Stack*, `Random`, `Craps` con `enum`, alcance y sobrecarga + **Lab #1** | `cap06_metodos/` |
| **Cap. 07** | Arreglos 1D, `for` mejorado, UML y simulación de cartas, paso por referencia, matrices 2D y `varargs` | `cap07_arreglos/` |
| **Cap. 08** | Clases avanzadas: `Tiempo2`, `this`, **Composición** (UML `Empleado`/`Fecha`), `enum` avanzado, `static`, `final` y paquetes | `cap08_clases_avanzadas/` |
| **Cap. 09** | Herencia: `extends`, `protected` vs. `private`, `super`, `@Override`, cadena de constructores, UML y `Object` | `cap09_herencia/` |
| **Cap. 10** | Polimorfismo: enlace dinámico, `abstract`, nómina, `instanceof`/downcasting, `final`, interfaz `PorPagar` + **Lab #2** | `cap10_polimorfismo/` |
| **Cap. 11** | **Programación Funcional en Java 26:** lambdas, `::`, interfaces funcionales, Streams, `Optional`, `sealed`, `Gatherers` + **Lab #3** | `cap11_funcional_java26/` |
| **Cap. 12** | **Manejo de Excepciones y `record` (Java 26):** jerarquía `Throwable`, `try/catch/finally`, `try-with-resources`, `throw/throws`, excepciones propias y `record` con constructor compacto | `cap12_excepciones_records/` |
| **Retos** | **5 Problemas Prácticos en Java 26:** Cuenta Segura, Inventario `record`, Envíos Polimórficos, Lector Resiliente de Notas y Analítica con Streams | En `index.html` (con pistas revelables) |

---

## Presentación 2: Spring Boot desde Cero

`spring-boot.html` continúa el curso (enlazada desde la portada, el índice y el cierre de `index.html`): qué es una **API** con la analogía de **la abeja que consume néctar de las flores** (ventajas y desventajas), **REST** y HTTP (métodos, códigos de estado y por qué importan, qué es **JSON**, REST vs. **GraphQL**, SOAP y gRPC) con un **laboratorio** que simula la API en el navegador, qué es **Spring Boot**, la **arquitectura por capas** (modelo, controlador, servicio, repositorio e inyección de dependencias), una **excepción central** (`JardinException`) con **manejador central** de errores (`@RestControllerAdvice` + `ProblemDetail`), **records** (por qué usarlos en los DTOs), **Lombok** y logs con `@Slf4j`, **`application.yml`** y perfiles, **Spring Initializr** con **Gradle**, **mvnrepository.com**, y el ejemplo ejecutable [`ejemplos-spring/jardin-api`](ejemplos-spring/README.md) (Spring Boot 4.2.0 + Gradle, datos en memoria, sin H2 ni base de datos).

## Presentación 3: Git y GitHub desde Cero

`git-github.html` complementa el curso (basada en *Git y GitHub: Fundamentos y Buenas Prácticas para Desarrolladores*, MSc. Kenji Kawaida Villegas, 2026): arranca con un **quiz diagnóstico interactivo** de 6 preguntas (con **Modo Autoevaluación** y **Modo Proyector** para aula), explica por qué es clave el control de versiones, deja clarísima la **diferencia entre Git y GitHub** (diagrama, tabla y 6 mitos desmentidos), incluye un **simulador visual de las 3 áreas de Git + GitHub Remoto**, cubre commits atómicos, `.gitignore`, ramas, merge/conflictos, SSH/PAT, Pull Requests, `git reflog`, SemVer/Actions y cierra comparando **GitHub, GitLab y Bitbucket**.

## Presentación 4: Spring Boot con Bases de Datos

`spring-datos.html` continúa `spring-boot.html` en **4 etapas y 12 módulos**:

| Etapa | Módulos |
| :--- | :--- |
| **A · Fundamentos** | 1. ¿Por qué una base de datos? (la RAM olvida, tablas, SQL/CRUD) · 2. JPA, Hibernate y Spring Data (ORM, `@Entity`, por qué no `record`) |
| **B · Construir con H2** | 3. Paso 1 con H2 · 4. Repositorios y `@Transactional` · 5. **Relaciones** (diagrama de clases UML, modelo de tablas, `@ManyToOne`, `@OneToMany`, `@ManyToMany`, lado dueño y `mappedBy`, `cascade`, entidad intermedia, LAZY/EAGER y N+1) · 6. **Mappers** (por qué DTOs, mapper manual, MapStruct, código generado) · 7. Ordenar y paginar · 8. Manejo de errores (excepción central `JardinException` + `ManejadorErrores`) |
| **C · Producción y secretos** | 9. Paso 2 con PostgreSQL · 10. Contraseñas en `application.yml` con `${DB_PASSWORD}` · 11. El `.env` y por qué nunca subirlo a GitHub |
| **D · Proyecto** | 12. `jardin-db`: estructura, ejecución, 66 pruebas por capa y ejercicios |

Incluye **cuatro laboratorios** (sigue las claves foráneas, páginas del jardín, ¿qué valor recibe `${DB_PASSWORD}`? y ¿qué llega a GitHub?) y el ejemplo ejecutable [`ejemplos-spring/jardin-db`](ejemplos-spring/jardin-db/README.md) (Spring Boot 4.2.0 + Gradle + MapStruct, H2 → PostgreSQL 18).

Ambas presentaciones explican **por qué usar perfiles** y cómo activarlos desde Gradle, IntelliJ, un JAR y Docker. Los dos proyectos incluyen **Dockerfile de dos etapas** (JDK 25 → JRE 25), `.dockerignore` y **`compose.yaml`**. El Compose de `jardin-api` inicia la **API en memoria**; el de `jardin-db` ejecuta **API + PostgreSQL**, activa el perfil `postgres` y espera a que la BD esté lista. Ambos permiten cambiar el puerto con `API_PORT` para ejecutarlos a la vez. Para trabajar con la API en IntelliJ, inicia solo la base de datos con `docker compose up -d postgres` desde `jardin-db`. Consulta los comandos completos en los README de cada proyecto.

---

## Cómo abrir la presentación web

### En local
Abre directamente `index.html` en tu navegador (Chrome, Safari, Firefox o Edge), o levanta un servidor estático simple:

```bash
python3 -m http.server 8080
# Luego abre http://localhost:8080
```

### Publicar en GitHub Pages
1. Sube este repositorio a GitHub.
2. Ve a **Settings → Pages**.
3. En **Source**, selecciona **Deploy from a branch** → rama `main` y carpeta `/ (root)`.
4. Guarda los cambios: en ~1 minuto tu guía estará disponible en `https://<tu-usuario>.github.io/<nombre-del-repo>/`.

---

## Cómo ejecutar los ejemplos en IntelliJ IDEA con Java 26

1. Abre **IntelliJ IDEA** → **File → Open** y selecciona la carpeta `ejemplos-java/`.
2. Ve a **File → Project Structure → Project** (`Cmd + ;` en macOS / `Ctrl + Alt + Shift + S` en Windows/Linux).
3. En **SDK**, selecciona **Add SDK → Download JDK...**, elige **Version 26** (*Oracle OpenJDK 26* o *Eclipse Temurin 26*) y fija **Language level: 26**.
4. Verifica que `src/` esté marcada como **Sources Root** y pulsa **Run** (`Shift + F10` / `Ctrl + Shift + R`) sobre cualquier clase con método `main`.

Consulta más detalles y comandos de transición a **Maven / Gradle + Spring Boot** en [`ejemplos-java/README.md`](ejemplos-java/README.md).

---

## Estructura del repositorio

```text
.
├── index.html          # Presentación interactiva Reveal.js (81 diapositivas)
├── styles.css          # Estilos del sistema visual y adaptación responsive
├── app.js              # Navegación, índice modal (M), copiar código y 3 laboratorios
├── spring-boot.html    # Presentación 2: API REST (abeja y flores), Spring Boot, Initializr y mvnrepository
├── spring-boot.css     # Estilos propios del deck de Spring Boot (badges HTTP, laboratorio del jardín)
├── spring-boot.js      # Navegación del deck 2 + simulador REST "la abeja visita el jardín"
├── git-github.html     # Presentación 3: Quiz diagnóstico, Git vs GitHub, flujo local, PRs, GitLab y Bitbucket
├── git-github.css      # Estilos propios del deck de Git/GitHub (quiz diagnóstico, simulador de 3 áreas, comparativas)
├── git-github.js       # Navegación del deck 3 + quiz diagnóstico interactivo + simulador visual Git/GitHub
├── spring-datos.html   # Presentación 4: JPA, relaciones, mappers, orden/paginación, errores, PostgreSQL y .env
├── spring-datos.css    # Estilos propios del deck 4 (escalera de prioridad, laboratorios de secretos)
├── spring-datos.js     # Navegación del deck 4 + labs de claves foráneas, paginación, ${DB_PASSWORD} y "¿qué llega a GitHub?"
├── ejemplos-spring/    # jardin-api (en memoria) y jardin-db (H2 → PostgreSQL con .env)
├── ejemplos-java/      # Proyecto IntelliJ IDEA con 18 archivos .java (Cap. 1–11)
│   ├── README.md
│   ├── ejemplos-java.iml
│   └── src/
├── PRODUCT.md          # Contexto y principios del producto
├── DESIGN.md           # Documentación del sistema visual
└── .gitignore
```
