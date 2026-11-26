# Cómo Programar en Java 26 · Guía Interactiva (Capítulos 1–10 + Funcional)

Presentación web interactiva y repositorio de ejemplos ejecutables en **Java 26** para **IntelliJ IDEA**, basados en *Cómo programar en Java* (Paul J. Deitel & Harvey M. Deitel, 7ª edición) y actualizados con sintaxis moderna, diagramas de clases UML, **Maven/Gradle** (preparación para Spring Boot) y **Programación Funcional**.

---

## Características principales

- **81 diapositivas en Reveal.js** con navegación bidimensional:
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
| **Cap. 11** | **Programación Funcional en Java 26:** lambdas, `::`, interfaces funcionales, Streams, `Optional`, `record`, `sealed`, `Gatherers` + **Lab #3** | `cap11_funcional_java26/` |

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
├── ejemplos-java/      # Proyecto IntelliJ IDEA con 18 archivos .java (Cap. 1–11)
│   ├── README.md
│   ├── ejemplos-java.iml
│   └── src/
├── PRODUCT.md          # Contexto y principios del producto
├── DESIGN.md           # Documentación del sistema visual
└── .gitignore
```
