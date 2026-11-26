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

Cada capítulo reúne en uno o pocos archivos los ejemplos que en la presentación aparecen con los nombres de Deitel (`Bienvenido1`, `Suma`, `Craps`, etc.). La columna derecha indica dónde encontrar cada tema.

| Archivo (ejecuta el que tenga `main`) | Temas de las diapositivas que contiene |
| :--- | :--- |
| `cap01_intro_java26/HolaCompactoJava26.java` | Archivo compacto: `void main()`, `IO.println`, `IO.readln` |
| `cap01_intro_java26/HolaJava26.java` | Clase con paquete y versión del JDK activo |
| `cap02_aplicaciones/AplicacionesBasicas.java` | `Bienvenido1`, `FormatosSalida`, `Suma` (`Scanner`), aritmética y `Comparacion` |
| `cap03_clases_objetos/PruebaCap03.java` | Usa `LibroCalificaciones.java` y `Cuenta.java` |
| `cap04_control_parte1/ControlParte1.java` | `Incremento`, `PromedioCentinela`, escalera `if...else` y `?:` |
| `cap05_control_parte2/ControlParte2.java` | `Interes`, `do...while`, `switch` moderno (`->`, `yield`, `case null`, `when`), `break`/`continue`, cortocircuito |
| `cap06_metodos/MetodosYCraps.java` | `BuscadorMaximo`, sobrecarga, alcance y `Craps` con `enum` |
| `cap07_arreglos/ArreglosCompletos.java` | Encuesta, `Carta`, `PaqueteDeCartas`, paso de arreglos, matriz 2D y `varargs` |
| `cap08_clases_avanzadas/ClasesAvanzadas.java` | `Tiempo2`, composición `Fecha`/`Empleado`, `enum Libro`, `static` e `import static` |
| `cap09_herencia/EmpleadoBaseMasComision.java` | Usa `EmpleadoPorComision.java` (`extends`, `super`, `@Override`) |
| `cap10_polimorfismo/SistemaNominaPolimorfico.java` | Usa `PorPagar.java`, `Factura.java` y `Empleado.java` (abstracta) + 4 subclases |
| `cap11_funcional_java26/ProgramacionFuncionalJava26.java` | Lambdas, interfaces funcionales, Streams, `Optional`, `record`, `sealed`, `switch` con patrones y `Gatherers` |

## Próximo paso del curso: Maven, Gradle y Spring Boot

En estos 11 módulos trabajamos con un proyecto puro de IntelliJ (`src/`) para enfocarnos al 100% en Java 26 y POO. Cuando pasemos a **Spring Boot**, utilizaremos **Maven** (`pom.xml`) o **Gradle** (`build.gradle`) generados desde [start.spring.io](https://start.spring.io):

- **Estructura estándar compartida:** `src/main/java` (código), `src/main/resources` (`application.properties`), `src/test/java` (pruebas).
- **Comandos clave con Wrapper:**
  - Maven: `./mvnw spring-boot:run` y `./mvnw clean package`
  - Gradle: `./gradlew bootRun` y `./gradlew clean build`

