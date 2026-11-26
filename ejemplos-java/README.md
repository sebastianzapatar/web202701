# Ejemplos de Java 26 · Deitel (Capítulos 1–10) + Programación Funcional

Proyecto organizado para trabajar directamente en **IntelliJ IDEA** con **JDK 26** (lanzado en marzo de 2026).

## Cómo abrir y ejecutar en IntelliJ IDEA con Java 26

1. Abre **IntelliJ IDEA** → **Open** y selecciona esta carpeta `ejemplos-java`.
2. Configura **JDK 26**:
   - Ve a **File → Project Structure → Project** (`Cmd + ;` en macOS / `Ctrl + Alt + Shift + S` en Windows/Linux).
   - En **SDK**, haz clic en **Add SDK → Download JDK...**, elige **Version: 26** (por ejemplo, *Oracle OpenJDK 26* o *Eclipse Temurin 26*) y pulsa **Download**.
   - En **Language level**, selecciona **26 (SDK default)**.
3. Verifica que la carpeta `src` esté marcada como **Sources Root** (icono azul).
4. Abre cualquier archivo con método `main` y pulsa el icono verde **▶ Run** (o `Ctrl + Shift + R` / `Shift + F10`).

## Atajos útiles en IntelliJ IDEA
- `main` + `Tab` → genera `public static void main(String[] args)`
- `sout` + `Tab` → genera `System.out.println()`
- `Cmd + N` (macOS) / `Alt + Insert` (Windows) → genera constructores, *getters*, *setters*, `toString()`, `equals()`
- `Cmd + Option + L` / `Ctrl + Alt + L` → formatea el código automáticamente
- Clic derecho sobre un paquete → **Diagrams → Show Diagram** *(IntelliJ Ultimate)* para generar diagramas UML de clases

## Estructura por capítulos
- `src/cap01_intro_java26/` — Primer programa moderno en Java 26 (`IO.println`, `void main()`, flujo JVM)
- `src/cap02_aplicaciones/` — `Bienvenido1`, `FormatosSalida`, `Suma` (`Scanner`), `Comparacion`
- `src/cap03_clases_objetos/` — `LibroCalificaciones`, `Cuenta`, `PruebaCap03`
- `src/cap04_control_parte1/` — `SeleccionCalificacion`, `PromedioCentinela`, `AnalisisExamen`, `Incremento`
- `src/cap05_control_parte2/` — `InteresCompuesto`, `PruebaDoWhile`, `SwitchCalificaciones`, `BreakContinueLogicos`
- `src/cap06_metodos/` — `BuscadorMaximo`, `Craps`, `AlcanceYSobrecarga`
- `src/cap07_arreglos/` — `EncuestaYForMejorado`, `Carta`, `PaqueteDeCartas`, `PasoArregloYMatrices2D`, `VarargsYConsola`
- `src/cap08_clases_avanzadas/` — `Tiempo2`, `Fecha`, `EmpleadoComposicion`, `Libro`, `StaticYFinal`
- `src/cap09_herencia/` — `EmpleadoPorComision`, `EmpleadoBaseMasComision`, `PruebaHerencia`
- `src/cap10_polimorfismo/` — `PorPagar`, `Factura`, `Empleado` (abstracta) + 4 subclases + `PruebaPolimorfismo`
- `src/cap11_funcional_java26/` — `LambdasEInterfaces`, `StreamsNomina`, `OptionalYJava26` (`record`, `sealed`, `switch`, `Gatherers`)

## Próximo paso del curso: Maven, Gradle y Spring Boot

En estos 11 módulos trabajamos con un proyecto puro de IntelliJ (`src/`) para enfocarnos al 100% en Java 26 y POO. Cuando pasemos a **Spring Boot**, utilizaremos **Maven** (`pom.xml`) o **Gradle** (`build.gradle`) generados desde [start.spring.io](https://start.spring.io):

- **Estructura estándar compartida:** `src/main/java` (código), `src/main/resources` (`application.properties`), `src/test/java` (pruebas).
- **Comandos clave con Wrapper:**
  - Maven: `./mvnw spring-boot:run` y `./mvnw clean package`
  - Gradle: `./gradlew bootRun` y `./gradlew clean build`

