---
name: Cómo Programar en Java 26 (Deitel + Funcional)
description: Sistema visual oscuro de alta legibilidad para guías docentes interactivas de Java 26, diagramas UML y laboratorios en vivo.
colors:
  cian-electrico: "#21b8d2"
  menta-terminal: "#00dbc2"
  coral-calido: "#f47a66"
  ambar-suave: "#ffbc7d"
  cobalto-real: "#1840f4"
  tinta-obsidiana: "#0d1117"
  indigo-nocturno: "#1e1b4b"
  pizarra-medianoche: "#0b1120"
  carbon-editor: "#141925"
  blanco-hielo: "#f4f7fb"
  niebla-fria: "#b8c4e0"
  texto-consola: "#d6fff9"
  comentario-codigo: "#a6bbd4"
typography:
  display:
    fontFamily: "Poppins, -apple-system, BlinkMacSystemFont, 'Segoe UI', sans-serif"
    fontSize: "4.5rem"
    fontWeight: 600
    lineHeight: 1.15
    letterSpacing: "-0.03em"
  headline:
    fontFamily: "Poppins, -apple-system, BlinkMacSystemFont, 'Segoe UI', sans-serif"
    fontSize: "3.28rem"
    fontWeight: 600
    lineHeight: 1.2
    letterSpacing: "-0.015em"
  title:
    fontFamily: "Poppins, -apple-system, BlinkMacSystemFont, 'Segoe UI', sans-serif"
    fontSize: "2.33rem"
    fontWeight: 600
    lineHeight: 1.25
    letterSpacing: "-0.015em"
  body:
    fontFamily: "Poppins, -apple-system, BlinkMacSystemFont, 'Segoe UI', sans-serif"
    fontSize: "1.33rem"
    fontWeight: 400
    lineHeight: 1.48
    letterSpacing: "0em"
  code:
    fontFamily: "'JetBrains Mono', ui-monospace, SFMono-Regular, monospace"
    fontSize: "0.87rem"
    fontWeight: 400
    lineHeight: 1.46
    letterSpacing: "0em"
  label:
    fontFamily: "'JetBrains Mono', ui-monospace, SFMono-Regular, monospace"
    fontSize: "0.81rem"
    fontWeight: 600
    lineHeight: 1.3
    letterSpacing: "0.02em"
rounded:
  xs: "4px"
  sm: "6px"
  md: "8px"
  lg: "10px"
  xl: "14px"
  pill: "999px"
spacing:
  space-1: "4px"
  space-2: "8px"
  space-3: "12px"
  space-4: "16px"
  space-5: "20px"
  space-6: "24px"
  space-8: "32px"
components:
  button-primary:
    backgroundColor: "{colors.menta-terminal}"
    textColor: "{colors.tinta-obsidiana}"
    typography: "{typography.label}"
    rounded: "{rounded.sm}"
    padding: "7px 12px"
  button-preset:
    backgroundColor: "{colors.cian-electrico}"
    textColor: "{colors.tinta-obsidiana}"
    typography: "{typography.label}"
    rounded: "{rounded.sm}"
    padding: "7px 12px"
  button-danger:
    backgroundColor: "{colors.coral-calido}"
    textColor: "{colors.tinta-obsidiana}"
    typography: "{typography.label}"
    rounded: "{rounded.sm}"
    padding: "7px 12px"
  button-warm:
    backgroundColor: "{colors.ambar-suave}"
    textColor: "{colors.tinta-obsidiana}"
    typography: "{typography.label}"
    rounded: "{rounded.sm}"
    padding: "7px 12px"
  hud-pill:
    backgroundColor: "{colors.pizarra-medianoche}"
    textColor: "{colors.blanco-hielo}"
    typography: "{typography.label}"
    rounded: "{rounded.pill}"
    padding: "7px 14px"
  chapter-tile:
    backgroundColor: "{colors.pizarra-medianoche}"
    textColor: "{colors.blanco-hielo}"
    rounded: "{rounded.md}"
    padding: "10px 10px"
  code-card:
    backgroundColor: "{colors.carbon-editor}"
    textColor: "{colors.blanco-hielo}"
    typography: "{typography.code}"
    rounded: "{rounded.lg}"
    padding: "13px 16px"
  lab-panel:
    backgroundColor: "{colors.pizarra-medianoche}"
    textColor: "{colors.blanco-hielo}"
    rounded: "{rounded.lg}"
    padding: "12px"
  lab-select:
    backgroundColor: "{colors.pizarra-medianoche}"
    textColor: "{colors.blanco-hielo}"
    rounded: "{rounded.sm}"
    padding: "7px 11px"
---

# Design System: Cómo Programar en Java 26 (Deitel + Funcional)

## Overview

**Creative North Star: "El Aula Nocturna de Código"**

Este sistema visual traduce la ergonomía de un IDE moderno a una experiencia editorial docente diseñada para proyectores de aula, sesiones largas de estudio y repaso autónomo en móvil. Sobre un lienzo oscuro que transiciona en diagonal de Tinta Obsidiana a Índigo Nocturno, cada elemento cumple una función pedagógica precisa: el código Java, los diagramas de clases UML y los laboratorios interactivos reciben máxima jerarquía visual, mientras los controles de navegación retroceden a un HUD discreto.

La densidad está calibrada para comprensión inmediata dentro del lienzo fijo de diapositivas (960×700 px en escritorio) sin recortes ni desplazamiento innecesario, colapsando limpiamente a un flujo vertical desplazable en pantallas móviles. Se rechazan explícitamente los fondos claros deslumbrantes, el texto con degradados, el exceso de animaciones decorativas y los bloques de código densos que se cortan en proyector.

**Key Characteristics:**
- Lienzo nocturno de bajo deslumbramiento con contraste alto (WCAG AA) para aula y estudio prolongado.
- Codificación cromática semántica consistente entre texto, diagramas UML, código y laboratorios.
- Precisión instrumental: controles táctiles claros, sin ornamento superfluo y transiciones breves de estado (140–180 ms).
- Paridad tipográfica entre prosa docente (**Poppins**) y código/datos tabulares (**JetBrains Mono**).

## Colors

Una paleta nocturna de alto contraste donde los acentos fríos (cian y menta) estructuran la arquitectura y la acción, mientras los acentos cálidos (coral y ámbar) señalan subtítulos, advertencias, visibilidad privada y pistas clave.

### Primary
- **Cian Eléctrico** (`cian-electrico`): Color titular de encabezados (`h1`–`h6`), bordes estructurales de clases UML, enlaces de navegación activos y botones de preajuste en laboratorios.
- **Menta Terminal** (`menta-terminal`): Acento principal de acción, código en línea, botones primarios de ejecución, bordes de interfaces UML (`<<interface>>`), estados de éxito y anillos de foco (`:focus-visible`).

### Secondary
- **Coral Cálido** (`coral-calido`): Subtítulos de portada y capítulo, atributos privados (`-`) en diagramas UML, cajas de advertencia y botones de reinicio o acción destructiva.
- **Ámbar Suave** (`ambar-suave`): Etiquetas de pista (`hint-card`), diamantes de composición UML, totales numéricos destacados, atajos de teclado (`M`) y resaltado de *downcasting*.

### Tertiary
- **Cobalto Real** (`cobalto-real`): Fondo estructural de encabezados de tabla (`th`) y bandas superiores de cajas de clase en diagramas UML.

### Neutral
- **Tinta Obsidiana** (`tinta-obsidiana`): Inicio del degradado base del lienzo y color de texto de alto contraste sobre botones rellenos de color brillante.
- **Índigo Nocturno** (`indigo-nocturno`): Extremo diagonal del lienzo principal, aportando profundidad sin perder neutralidad fría.
- **Pizarra Medianoche** (`pizarra-medianoche`): Superficie opaca para paneles de laboratorio, selectores, entradas de formulario, chips de código sobre encabezados cobalto y diálogos modales.
- **Carbón Editor** (`carbon-editor`): Superficie dedicada exclusivamente a bloques de código Java con resaltado Monokai.
- **Blanco Hielo** (`blanco-hielo`): Texto principal de lectura y encabezados dentro de paneles oscuros.
- **Niebla Fría** (`niebla-fria`): Texto secundario, entradillas (`slide-lead`), notas al pie y metadatos de laboratorios.
- **Texto Consola** (`texto-consola`): Salidas simuladas de terminal y trazas de ejecución en vivo.
- **Comentario Código** (`comentario-codigo`): Comentarios Java en itálica con contraste legible sobre Carbón Editor.

### Named Rules
**The Semantic Accent Rule.** Cada color de acento conserva un único significado en toda la guía: Cian Eléctrico para estructura y títulos, Menta Terminal para acción e interfaces, Coral Cálido para subtítulos/privacidad/alertas y Ámbar Suave para pistas y totales. Nunca intercambiar roles por mera variedad visual.

**The Cobalt Chip Contrast Rule.** Todo código en línea colocado dentro de un encabezado Cobalto Real (`th`) debe renderizarse en Blanco Hielo sobre chip Pizarra Medianoche (`18.7:1`), nunca en Menta Terminal translúcido.

## Typography

**Display Font:** Poppins (con respaldo `-apple-system, BlinkMacSystemFont, "Segoe UI", sans-serif`)
**Body Font:** Poppins (con respaldo del sistema)
**Label/Mono Font:** JetBrains Mono (con respaldo `ui-monospace, SFMono-Regular, monospace`)

**Character:** Poppins aporta geometría amable y escaneabilidad rápida en mayúsculas para proyección en aula, mientras JetBrains Mono entrega precisión técnica, distinción inequívoca de símbolos Java y alineación tabular en tablas y métricas.

### Hierarchy
- **Display** (`600`, `1.9em` sobre base `38px` en escritorio / `clamp(1.55rem, 6.2vw, 2.05rem)` en móvil, `letter-spacing: -0.03em`): Títulos de portada y cierre en mayúsculas con `text-wrap: balance`.
- **Headline** (`600`, `1.38em` escritorio / `clamp(1.3rem, 5.2vw, 1.7rem)` móvil, `letter-spacing: -0.015em`): Portadas de capítulo (`h2`) en Cian Eléctrico.
- **Title** (`600`, `0.98em` escritorio / `clamp(1.08rem, 4.4vw, 1.35rem)` móvil): Títulos de diapositiva (`h3`) siempre en una o dos líneas limpias.
- **Body** (`400`, `0.54em–0.56em` escritorio / `0.9rem–0.92rem` móvil, `line-height: 1.48`): Prosa explicativa, cajas conceptuales y listas con medida máxima de `68ch` en portadas.
- **Code** (`400`, `0.335em–0.37em` escritorio / `12.8px` móvil, `line-height: 1.46`): Ejemplos Java comentados línea por línea, consolas y código generado en vivo.
- **Label** (`600`, `11.5px–14px`, `tabular-nums`): Numeración de capítulos, métricas de laboratorio, cabeceras de tarjetas de código y controles del HUD.

### Named Rules
**The Responsive Class Floor Rule.** Nunca usar `style="font-size: ...em"` en línea para compactar contenido de escritorio; usar siempre clases dedicadas (`.step-list--compact`, `.box--compact`, `.feature-list--compact`, `.hint-card--compact`) que se restablecen a `≥ 0.88rem` (`14px`) bajo `max-width: 768px`.

**The Tabular Data Rule.** Todas las tablas, contadores de diapositivas, frecuencias de dados y totales de nómina deben usar `font-variant-numeric: tabular-nums` para evitar saltos horizontales al actualizarse.

## Layout

El sistema opera sobre un lienzo de presentación bidimensional (Reveal.js): navegación horizontal entre capítulos (`← →`) y vertical dentro de cada capítulo (`↑ ↓`). En escritorio utiliza la escala fija de `960×700 px` con base tipográfica de `38px` y cuadrículas explícitas: portada de 6×2 tarjetas (`repeat(6, minmax(0, 1fr))`), comparaciones en 2 columnas (`split-grid`, `split-grid--wide` `1.2fr / 0.8fr`, `split-grid--code` `1.32fr / 0.68fr`) y laboratorios lado a lado (`lab-grid`).

El ritmo espacial sigue una escala estricta de 4 px (`4`, `8`, `12`, `16`, `20`, `24`, `32px`), manteniendo cada diapositiva por debajo de `650px` de altura total en escritorio para respetar el HUD superior fijo y los controles de esquina inferior derecha. En pantallas `≤ 768px` se desactiva el escalado fijo de Reveal.js (`disableLayout: true`), cada diapositiva activa pasa a columna desplazable vertical (`overflow-y: auto`) con áreas seguras (`env(safe-area-inset-*)`), la grilla de portada cambia a 2 columnas y todos los `split-grid`/`lab-grid` apilan a 1 columna. Cuando no hay red disponible, `body.reveal-offline` convierte todas las diapositivas en un documento continuo centrado de `min(980px, 100%)`.

## Elevation & Depth

El sistema utiliza una estrategia híbrida de **capas tonales oscuras + sombras ambientales suaves**. El lienzo base (`tinta-obsidiana` → `indigo-nocturno`) sostiene capas translúcidas (`rgba(255,255,255,0.048)`) y paneles opacos (`pizarra-medianoche` / `carbon-editor`) separados por bordes translúcidos de `1px` teñidos con el color de rol. Las sombras nunca son halos de color ni bloques duros: solo aportan separación ambiental a contenedores de foco (cajas, tarjetas de código, HUD flotante y diálogo modal).

### Shadow Vocabulary
- **Card / HUD Ambient** (`0 8px 24px rgba(0, 0, 0, 0.22)` a `0.28`): Cajas conceptuales y píldoras flotantes del HUD superior.
- **Code Surface Lift** (`0 12px 32px rgba(0, 0, 0, 0.38)`): Tarjetas de código Java para destacarlas como artefacto central de cada diapositiva.
- **Modal Overlay Depth** (`0 24px 64px rgba(0, 0, 0, 0.65)`): Diálogo del índice de capítulos (`<dialog>`) sobre telón oscuro con desenfoque sutil (`backdrop-filter: blur(4px)`).

### Named Rules
**The Full-Border Container Rule.** Ninguna caja o tarjeta redondeada utiliza barras gruesas en un solo lateral; la jerarquía se expresa mediante borde completo de `1px`, tinte sutil de fondo y etiqueta de color semántico.

## Shapes

Geometría sobria y consistente de esquinas suavemente redondeadas escaladas por jerarquía de contenedor: `4px` en indicadores de tecla, `6px` en botones y selectores de laboratorio, `8px` en ítems de lista y salidas de consola, `10px` en tarjetas de código, tablas y paneles de laboratorio, `14px` en el diálogo modal y `999px` (píldora completa) en el HUD superior y chips temáticos. Los diagramas UML son SVG vectoriales nativos con trazo consistente (`1.5–2px`), tres compartimentos delimitados por líneas horizontales finas y flechas estándar UML (triángulo hueco para herencia `extends`, diamante relleno para composición y línea punteada para `implements` / `permits`).

## Components

Controles precisos y didácticos, con estados claros de interacción (`hover`, `active`, `focus-visible`, `disabled`) y objetivos táctiles `≥ 40–44px` en dispositivos táctiles.

### Buttons
- **Shape:** Rectángulo suavemente redondeado (`6px`), tipografía Poppins Semibold, `white-space: nowrap`.
- **Primary:** Relleno Menta Terminal (`menta-terminal`) con texto Tinta Obsidiana (`tinta-obsidiana`), relleno interno `7px 12px`.
- **Hover / Focus:** Elevación sutil de brillo (`filter: brightness(1.08)`), descenso táctil de `1px` al pulsar (`:active`), anillo de foco `2px solid` Menta Terminal con `outline-offset: 2px` (`:focus-visible`) y transición rápida de `140ms ease-out`.
- **Secondary / Ghost / Variants:** Preajuste en Cian Eléctrico, Reinicio/Alerta en Coral Cálido, Acción secundaria cálida en Ámbar Suave (todos con texto Tinta Obsidiana), y variante fantasma translúcida con borde blanco al 24% y texto Blanco Hielo.

### Chips
- **Style:** Píldoras completas (`999px`) con fondo Pizarra Medianoche translúcido, borde Cian Eléctrico al 32% y texto Niebla Fría (`topic-chip`), además de chips de resultado en el laboratorio de Streams (`8px` de radio, fondo y borde tintados en Menta Terminal).
- **State:** Estáticos informativos en portadas de capítulo; reactivos a filtros en el laboratorio de Streams.

### Cards / Containers
- **Corner Style:** `8px` en tarjetas de acceso de portada e ítems de lista; `10px` en cajas conceptuales, pistas y paneles de laboratorio.
- **Background:** Translúcido al 4.8% sobre el lienzo en cajas conceptuales; tinte cálido al 7.5% en pistas y alertas; Pizarra Medianoche opaco con retícula de puntos radiales (`18px`) en etapas de laboratorio.
- **Shadow Strategy:** Sombra ambiental suave (`Card / HUD Ambient`) en cajas; `Code Surface Lift` en tarjetas de código.
- **Border:** Borde completo `1px solid` teñido según rol (Cian Eléctrico por defecto, Coral Cálido en alertas, Menta Terminal en respuestas, Ámbar Suave en pistas).
- **Internal Padding:** `10px–18px` según densidad del contenedor.

### Inputs / Fields
- **Style:** Fondo Pizarra Medianoche, borde `1px` Cian Eléctrico translúcido, radio `6px`, relleno `7px 11px`, texto blanco (`lab-input` en JetBrains Mono, `lab-select` en Poppins).
- **Focus:** Anillo `2px solid` Menta Terminal con separación de `2px`.
- **Error / Disabled:** Opacidad `0.42` y cursor `not-allowed` en deshabilitado; etiquetas accesibles `.sr-only` para lectores de pantalla.

### Navigation
- **HUD Superior Fijo:** Dos píldoras flotantes (`999px`, `backdrop-filter: blur(10px)`) que muestran capítulo/posición actual y el disparador del índice (`M`).
- **Diálogo de Índice (`<dialog>`):** Lista interactiva de los 13 destinos con insignia numérica tabular, estado activo en Menta Terminal y cierre por `Esc` o clic externo.
- **Grilla de Portada:** 12 tarjetas interactivas (`chapter-tile`) en cuadrícula 6×2 (2×6 en móvil), destacando el entorno IntelliJ + JDK 26 y el Capítulo 11 Funcional con tinte cálido sutil.

### Code Card & UML Diagrams
- **Code Card:** Contenedor Carbón Editor (`10px`) con barra superior que muestra ruta exacta del archivo Java en `ejemplos-java/src/`, etiqueta de sección y botón **Copiar** con confirmación visual en Menta Terminal (`1.6s`), seguido opcionalmente de bloque de salida simulada (`console-out`).
- **Diagramas UML:** SVG escalables (`max-width: 100%; height: auto`) con tres compartimentos, prefijos `-` (Coral) / `+` (Menta) y etiquetas de estereotipo (`<<constructor>>`, `<<interface>>`, `<<sealed interface>>`, `<<record>>`).

### Interactive Lab Panels
- Estructura modular (`.lab-shell`): barra superior de controles, franja de retroalimentación en vivo (`aria-live="polite"`) y dos paneles simétricos con métricas tabulares en cabecera (Call Stack + Dados `Random`, Despacho Polimórfico `PorPagar[]` y Pipeline de Streams Java 26).

## Do's and Don'ts

### Do:
- **Do** mantener cada diapositiva por debajo de `650px` de altura renderizada en escritorio para evitar colisiones con el HUD superior y los controles de Reveal.js.
- **Do** utilizar las clases `.code-card--compact`, `.box--compact`, `.feature-list--compact` y `.step-list--compact` cuando una diapositiva combine varios bloques, preservando legibilidad `≥ 14px` en móvil.
- **Do** mantener el contraste de código en encabezados de tabla (`th`) con texto Blanco Hielo sobre fondo Pizarra Medianoche (`The Cobalt Chip Contrast Rule`).
- **Do** dibujar iconos y diagramas UML como SVG vectoriales limpios con trazo consistente y colores de la paleta semántica.
- **Do** respetar `prefers-reduced-motion: reduce` desactivando transiciones de desplazamiento y transformación.

### Don't:
- **Don't** introducir fondos claros, texto con degradados ni animaciones decorativas de entrada que distraigan en proyector.
- **Don't** aplicar `style="font-size: ...em"` en línea sobre texto de cuerpo o listas, ya que rompe el piso tipográfico móvil de `16px`.
- **Don't** usar barras gruesas laterales en cajas redondeadas ni sombras sólidas sin difuminado (`4px 4px 0`).
- **Don't** usar emojis como sistema de iconos de interfaz en botones, navegación o diagramas técnicos.
- **Don't** duplicar código sin comentarios o sin correspondencia real con los paquetes de `ejemplos-java/src/`.
