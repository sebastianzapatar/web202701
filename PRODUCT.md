# Product

<!-- impeccable:product-schema 1 -->

## Platform

web

## Users

Estudiantes universitarios de programación que cursan fundamentos de Java y Programación Orientada a Objetos. Usan la guía en dos escenarios principales:
- **En clase (presencial o virtual):** siguiendo la presentación diapositiva a diapositiva mientras el docente explica conceptos, diagramas UML y demostraciones en vivo.
- **Repaso autónomo:** navegando por capítulos concretos desde computador o móvil, copiando y ejecutando los ejemplos en IntelliJ IDEA con JDK 26 para afianzar la práctica.

## Product Purpose

Proporcionar una guía interactiva de estudio y repaso en español que traduzca y organice los Capítulos 1 al 10 de *Cómo programar en Java* (Paul J. Deitel & Harvey M. Deitel, 7ª edición) y los actualice a **Java 26**, **Programación Funcional** y el flujo real de trabajo con **IntelliJ IDEA**. El éxito se mide en que el estudiante comprenda cada concepto teórico, visualice el diseño orientado a objetos mediante diagramas de clases UML, experimente con laboratorios interactivos y pueda abrir y ejecutar todos los ejemplos comentados directamente en IntelliJ IDEA.

## Positioning

Combina la estructura didáctica probada de Deitel (enfoque *early objects*, ejemplos progresivos como `LibroCalificaciones`, `Cuenta`, `PaqueteDeCartas`, `Tiempo2`, `Empleado` y `PorPagar`) con la realidad del ecosistema **Java 26** (JEP 512, expresiones `switch`, `record`, `sealed interface`, Streams API y `Gatherers`), enlazando cada tema de la presentación web con su archivo `.java` ejecutable y comentado línea por línea en el repositorio de IntelliJ IDEA.

## Operating Context

- **Despliegue:** Sitio estático publicado en **GitHub Pages** (mismo flujo de publicación que los repositorios docentes del autor, como `sebastianzapatar.github.io/repasoestructuras/`), sin backend ni paso de compilación web obligatorio.
- **Entorno de programación del curso:** **IntelliJ IDEA** configurado con **JDK 26** (*Language level: 26*), abriendo el módulo local `ejemplos-java/` (`src/` marcado como *Sources Root*).
- **Material fuente:** Libro de referencia *Cómo programar en Java* (Deitel, 7ª edición, Pearson 2008), usado únicamente como consulta local y **excluido del repositorio por derechos de autor** (`*.pdf` en `.gitignore`).
- **Ritual de uso:** Navegación bidimensional por capítulos (`← →`) y subtemas (`↑ ↓`), salto rápido con el índice de capítulos (`M`) y ejecución paralela de los paquetes `cap01_intro_java26` a `cap11_funcional_java26` en IntelliJ IDEA.

## Capabilities and Constraints

- **Alcance curricular confirmado:** Exclusivamente Capítulos 1 al 10 de Deitel más el módulo dedicado a Programación Funcional y novedades de Java 26 (Capítulo 11). No ampliar a capítulos posteriores (GUI Swing avanzada, colecciones, hilos o JDBC) salvo solicitud explícita.
- **Autocontenido y estático:** Debe funcionar al abrirse directamente desde GitHub Pages o en local (`index.html`, `styles.css`, `app.js`), incluyendo modo *offline* de respaldo cuando los recursos CDN no estén disponibles.
- **Código Java verificado y comentado:** Todos los ejemplos deben estar extensamente comentados en español, reflejar sintaxis válida para JDK 26 y mantener paridad con los archivos en `ejemplos-java/src/`.
- **Interactivos integrados:** Tres laboratorios en el navegador (Pila de Llamadas y Dados `Random` en Cap. 6, Despacho Polimórfico `PorPagar[]` en Cap. 10, y Pipeline de Streams en Cap. 11) más diagramas de clases UML en todos los capítulos de POO (Caps. 3, 7, 8, 9, 10 y 11).
- **Sin datos inventados:** No añadir testimonios, métricas de estudiantes ni evaluaciones externas ficticias.

## Brand Commitments

- **Idioma y tono:** Español técnico claro, docente y directo, conservando la terminología oficial de Deitel en español (`LibroCalificaciones`, `EmpleadoPorComision`, `PorPagar`, etc.) junto a los términos estándar de Java (`bytecode`, `JVM`, `record`, `sealed`, `Stream`).
- **Coherencia familiar:** Pertenece a la misma serie de presentaciones docentes web del autor (`sebastianzapatar.github.io/repasoestructuras/`), orientada a estudio guiado con Reveal.js.

## Evidence on Hand

- Presentación web estática completa (81 diapositivas): `index.html`, `styles.css`, `app.js`.
- Proyecto ejecutable para IntelliJ IDEA con 18 archivos `.java` comentados: `ejemplos-java/README.md`, `ejemplos-java/ejemplos-java.iml` y `ejemplos-java/src/cap01_intro_java26/` hasta `cap11_funcional_java26/`.
- Material de referencia bibliográfica: *Cómo programar en Java* (Deitel, 7ª ed.) únicamente como consulta local fuera de control de versiones (bloqueado por `.gitignore` por derechos de autor).
- Ausencias conocidas: sin entorno JDK instalado actualmente en el `PATH` local de la máquina de edición (los estudiantes descargan JDK 26 desde IntelliJ IDEA); sin suite de pruebas JUnit automatizada ni ejercicios calificables integrados.

## Product Principles

1. **Claridad pedagógica antes que densidad:** Cada diapositiva debe leerse completa sin recortes ni desplazamiento forzado en proyector o escritorio, priorizando ejemplos comentados línea por línea.
2. **Puente explícito entre teoría y código ejecutable:** Cada concepto clave y diagrama UML debe corresponder a un ejemplo real y organizado dentro de `ejemplos-java/src/` listo para correr en IntelliJ IDEA.
3. **Fidelidad a Deitel actualizada a Java 26:** Preservar los modelos clásicos del libro (Caps. 1–10) mientras se muestra su evolución idiomática en Java 26 y programación funcional.
4. **Cero fricción de despliegue y acceso:** Mantener arquitectura estática lista para GitHub Pages, navegable con teclado, ratón y dispositivos móviles, y resiliente sin conexión.

## Accessibility & Inclusion

- Cumplir contraste mínimo **WCAG AA** (`≥ 4.5:1` en texto normal y código en encabezados, `≥ 3:1` en títulos grandes).
- Navegación completa por teclado (`← → ↑ ↓`, `M` para abrir el índice, `Esc` para cerrar diálogos) y foco visible en todos los controles interactivos.
- Adaptación móvil legible (`≥ 14px` en cuerpo y objetivos táctiles cómodos) y respeto a `prefers-reduced-motion`.
