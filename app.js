(function () {
  'use strict';

  const CHAPTERS = [
    { h: 0, num: '00', title: 'Portada', sub: 'Java 26 · Quiz · Cap. 1–12 · 5 Problemas' },
    { h: 1, num: 'QZ', title: 'Quiz Diagnóstico', sub: '6 preguntas iniciales (Autoevaluación / Proyector)' },
    { h: 2, num: '01', title: 'Intro, Java 26, IntelliJ y Maven/Gradle', sub: 'JDK 26, IntelliJ, Maven/Gradle (Spring Boot), JVM y POO' },
    { h: 3, num: '02', title: 'Aplicaciones en Java', sub: 'print/printf, Scanner, memoria y operadores' },
    { h: 4, num: '03', title: 'Clases y Objetos + UML', sub: 'Encapsulamiento, constructores, Cuenta y UML' },
    { h: 5, num: '04', title: 'Instrucciones de Control I', sub: 'if/else, while, contador, centinela y ++/--' },
    { h: 6, num: '05', title: 'Instrucciones de Control II', sub: 'for, do...while, switch (->), break/continue' },
    { h: 7, num: '06', title: 'Métodos al Detalle', sub: 'static, Math, Call Stack, Random, enum y sobrecarga' },
    { h: 8, num: '07', title: 'Arreglos y UML Cartas', sub: '1D, for-each, diagrama Cartas, referencia, 2D y varargs' },
    { h: 9, num: '08', title: 'Clases Avanzadas y Composición', sub: 'this, Tiempo2, UML composición, enum, static y final' },
    { h: 10, num: '09', title: 'POO: Herencia y UML', sub: 'extends, protected vs private, super, UML y Object' },
    { h: 11, num: '10', title: 'POO: Polimorfismo e Interfaces', sub: 'abstract, nómina, instanceof, PorPagar y Lab' },
    { h: 12, num: '11', title: 'Programación Funcional (Java 26)', sub: 'Lambdas, Streams, Optional, sealed y Lab' },
    { h: 13, num: '12', title: 'Excepciones y record (Java 26)', sub: 'Throwable, try/catch/finally, throw, record y constructor compacto' },
    { h: 14, num: 'RT', title: '5 Problemas Prácticos', sub: 'Retos progresivos de POO, record, excepciones y Streams' },
    { h: 15, num: 'FIN', title: 'Proyecto IntelliJ y Cierre', sub: 'Abrir ejemplos-java/ en IntelliJ y practicar' }
  ];

  // ===== 1. Reveal.js Initialization (matching reference responsive config) =====
  const mobileQuery = window.matchMedia('(max-width: 768px)');
  const hasReveal = typeof window.Reveal !== 'undefined';

  if (hasReveal) {
    Reveal.initialize({
      controls: true,
      progress: true,
      slideNumber: 'c/t',
      center: !mobileQuery.matches,
      disableLayout: mobileQuery.matches,
      hash: true,
      navigationMode: 'default',
      transition: 'slide',
      plugins: typeof window.RevealHighlight !== 'undefined' ? [RevealHighlight] : []
    });

    const syncRevealViewport = function (e) {
      Reveal.configure({
        disableLayout: e.matches,
        center: !e.matches
      });
      if (!e.matches) {
        Reveal.layout();
      }
    };

    if (typeof mobileQuery.addEventListener === 'function') {
      mobileQuery.addEventListener('change', syncRevealViewport);
    } else if (typeof mobileQuery.addListener === 'function') {
      mobileQuery.addListener(syncRevealViewport);
    }
  } else {
    document.body.classList.add('reveal-offline');
  }

  // ===== 2. HUD & Chapter Index Drawer =====
  const hudChapterEl = document.getElementById('hud-chapter-label');
  const hudPosEl = document.getElementById('hud-slide-pos');
  const drawer = document.getElementById('chapter-drawer');
  const drawerList = document.getElementById('chapter-drawer-list');
  const openDrawerBtns = document.querySelectorAll('[data-open-drawer]');
  const closeDrawerBtn = document.getElementById('close-chapter-drawer');

  function getSlideCountForH(hIndex) {
    const topSections = document.querySelectorAll('.reveal .slides > section');
    const sec = topSections[hIndex];
    if (!sec) return 1;
    const subs = sec.querySelectorAll(':scope > section');
    return subs.length || 1;
  }

  function jumpToSlide(h, v) {
    if (hasReveal) {
      Reveal.slide(h, v || 0);
    } else {
      const topSections = document.querySelectorAll('.reveal .slides > section');
      if (topSections[h]) {
        topSections[h].scrollIntoView({ behavior: 'smooth' });
      }
    }
    if (drawer && drawer.open) {
      drawer.close();
    }
  }

  function buildDrawer() {
    if (!drawerList) return;
    drawerList.innerHTML = '';
    CHAPTERS.forEach(function (ch) {
      const count = getSlideCountForH(ch.h);
      const btn = document.createElement('button');
      btn.type = 'button';
      btn.className = 'drawer-item';
      btn.dataset.chapterH = String(ch.h);
      btn.innerHTML =
        '<span class="drawer-item__left">' +
          '<span class="drawer-item__num">' + ch.num + '</span>' +
          '<span class="drawer-item__text">' +
            '<span class="drawer-item__title">' + ch.title + '</span>' +
            '<span class="drawer-item__sub">' + ch.sub + '</span>' +
          '</span>' +
        '</span>' +
        '<span class="drawer-item__count">' + count + (count === 1 ? ' slide' : ' slides') + '</span>';
      btn.addEventListener('click', function () {
        jumpToSlide(ch.h, 0);
      });
      drawerList.appendChild(btn);
    });
  }

  function updateHud() {
    const indices = hasReveal ? Reveal.getIndices() : { h: 0, v: 0 };
    const ch = CHAPTERS[indices.h] || CHAPTERS[0];
    const totalV = getSlideCountForH(indices.h);
    if (hudChapterEl) {
      hudChapterEl.textContent =
        ch.num === '00' || ch.num === 'FIN' || ch.num === 'QZ' || ch.num === 'RT'
          ? ch.title
          : 'Cap. ' + parseInt(ch.num, 10) + ' · ' + ch.title;
    }
    if (hudPosEl) {
      hudPosEl.textContent = totalV > 1
        ? (indices.v + 1) + '/' + totalV
        : (indices.h + 1) + '/' + CHAPTERS.length;
    }
    if (drawerList) {
      drawerList.querySelectorAll('.drawer-item').forEach(function (item) {
        item.classList.toggle('is-active', Number(item.dataset.chapterH) === indices.h);
      });
    }
  }

  function openDrawer() {
    if (!drawer) return;
    updateHud();
    if (typeof drawer.showModal === 'function') {
      if (!drawer.open) drawer.showModal();
    } else {
      drawer.setAttribute('open', 'open');
    }
  }

  openDrawerBtns.forEach(function (btn) {
    btn.addEventListener('click', openDrawer);
  });

  if (closeDrawerBtn && drawer) {
    closeDrawerBtn.addEventListener('click', function () {
      drawer.close();
    });
    drawer.addEventListener('click', function (e) {
      const rect = drawer.getBoundingClientRect();
      const inside =
        e.clientX >= rect.left &&
        e.clientX <= rect.right &&
        e.clientY >= rect.top &&
        e.clientY <= rect.bottom;
      if (!inside) drawer.close();
    });
  }

  document.querySelectorAll('[data-jump-h]').forEach(function (el) {
    el.addEventListener('click', function () {
      const h = Number(el.dataset.jumpH || 0);
      const v = Number(el.dataset.jumpV || 0);
      jumpToSlide(h, v);
    });
  });

  document.addEventListener('keydown', function (e) {
    const tag = (e.target && e.target.tagName) || '';
    if (tag === 'INPUT' || tag === 'TEXTAREA' || tag === 'SELECT') return;
    if ((e.key === 'm' || e.key === 'M') && !e.metaKey && !e.ctrlKey && !e.altKey) {
      e.preventDefault();
      if (drawer && drawer.open) {
        drawer.close();
      } else {
        openDrawer();
      }
    }
  });

  buildDrawer();
  updateHud();
  if (hasReveal) {
    Reveal.on('ready', updateHud);
    Reveal.on('slidechanged', updateHud);
  }

  // ===== 3. Copy-to-Clipboard Buttons for Code Cards =====
  document.querySelectorAll('.code-card').forEach(function (card) {
    const bar = card.querySelector('.code-card__bar');
    const codeEl = card.querySelector('pre code');
    if (!bar || !codeEl) return;
    const btn = document.createElement('button');
    btn.type = 'button';
    btn.className = 'copy-btn';
    btn.setAttribute('aria-label', 'Copiar código Java');
    btn.textContent = 'Copiar';
    btn.addEventListener('click', function () {
      const text = codeEl.textContent || '';
      if (navigator.clipboard && navigator.clipboard.writeText) {
        navigator.clipboard.writeText(text).then(function () {
          btn.textContent = 'Copiado';
          btn.classList.add('is-copied');
          setTimeout(function () {
            btn.textContent = 'Copiar';
            btn.classList.remove('is-copied');
          }, 1600);
        });
      }
    });
    bar.appendChild(btn);
  });

  // ===== 4. Interactive Lab #1 (Cap. 6): Call Stack & Random Dice Lab =====
  // Traza de BuscadorMaximo (Fig. 6.3): buscador.maximo(4, 9.5, 7.2)
  const stackSteps = [
    {
      frames: [
        { fn: 'main(String[] args)', vars: 'buscador = new BuscadorMaximo()' }
      ],
      msg: '1. La JVM crea el registro de activación de main() en el fondo de la pila.'
    },
    {
      frames: [
        { fn: 'main(String[] args)', vars: 'buscador, resultado = ?' },
        { fn: 'maximo(4.0, 9.5, 7.2)', vars: 'x=4.0, y=9.5, z=7.2, valorMaximo=4.0' }
      ],
      msg: '2. main() invoca buscador.maximo(4, 9.5, 7.2): se apila (PUSH) un nuevo registro con copias de los argumentos (el int 4 se promueve a 4.0).'
    },
    {
      frames: [
        { fn: 'main(String[] args)', vars: 'buscador, resultado = ?' },
        { fn: 'maximo(4.0, 9.5, 7.2)', vars: 'y > valorMaximo → valorMaximo=9.5 · z > 9.5? no → return 9.5' }
      ],
      msg: '3. maximo() evalúa sus if en el tope de la pila (LIFO: último en entrar, primero en salir).'
    },
    {
      frames: [
        { fn: 'main(String[] args)', vars: 'resultado = 9.5' }
      ],
      msg: '4. maximo() termina (POP) y devuelve 9.5 a main(). Sus variables locales (x, y, z, valorMaximo) desaparecen.'
    },
    {
      frames: [
        { fn: 'main(String[] args)', vars: 'resultado = 9.5' },
        { fn: 'System.out.printf(...)', vars: '"El máximo es: %.2f%n", 9.5' }
      ],
      msg: '5. main() llama a printf: se apila un nuevo registro, imprime "El máximo es: 9.50" y al terminar se desapila (POP).'
    }
  ];

  let stackIdx = 0;
  const stackStage = document.getElementById('callstack-stage');
  const stackFeedback = document.getElementById('cap6-lab-feedback');
  const stackDepthEl = document.getElementById('callstack-depth');
  const btnStackStep = document.getElementById('btn-stack-step');
  const btnStackReset = document.getElementById('btn-stack-reset');

  function renderCallStack() {
    if (!stackStage) return;
    const state = stackSteps[stackIdx];
    stackStage.innerHTML = '';
    const reversed = state.frames.slice().reverse();
    reversed.forEach(function (f, i) {
      const div = document.createElement('div');
      div.className = 'stack-frame' + (i === 0 ? ' stack-frame--top' : '');
      div.innerHTML =
        '<span class="stack-frame__fn">' + (i === 0 ? 'TOP → ' : '') + f.fn + '</span>' +
        '<span class="stack-frame__vars">' + f.vars + '</span>';
      stackStage.appendChild(div);
    });
    if (stackDepthEl) stackDepthEl.textContent = String(state.frames.length);
    if (stackFeedback) {
      stackFeedback.textContent = state.msg;
      stackFeedback.className = 'lab-feedback lab-feedback--success';
    }
  }

  if (btnStackStep) {
    btnStackStep.addEventListener('click', function () {
      stackIdx = (stackIdx + 1) % stackSteps.length;
      renderCallStack();
    });
  }
  if (btnStackReset) {
    btnStackReset.addEventListener('click', function () {
      stackIdx = 0;
      renderCallStack();
    });
  }
  renderCallStack();

  // Dice frequency simulator (Deitel Fig. 6.8: 1 + random.nextInt(6))
  const diceCounts = [0, 0, 0, 0, 0, 0];
  let diceTotal = 0;
  const diceBarsEl = document.getElementById('dice-bars');
  const diceTotalEl = document.getElementById('dice-total');

  function renderDice() {
    if (!diceBarsEl) return;
    diceBarsEl.innerHTML = '';
    const maxCount = Math.max(1, Math.max.apply(null, diceCounts));
    for (let face = 1; face <= 6; face++) {
      const count = diceCounts[face - 1];
      const pct = diceTotal > 0 ? ((count / diceTotal) * 100).toFixed(1) : '0.0';
      const widthPct = diceTotal > 0 ? Math.max(2, (count / maxCount) * 100) : 0;
      const row = document.createElement('div');
      row.className = 'dice-row';
      row.innerHTML =
        '<span>Cara ' + face + '</span>' +
        '<div class="dice-track"><div class="dice-fill" style="width:' + widthPct + '%"></div></div>' +
        '<span>' + count + ' (' + pct + '%)</span>';
      diceBarsEl.appendChild(row);
    }
    if (diceTotalEl) diceTotalEl.textContent = String(diceTotal);
  }

  function rollDice(n) {
    for (let i = 0; i < n; i++) {
      const cara = Math.floor(Math.random() * 6); // equivalente a random.nextInt(6)
      diceCounts[cara]++;
      diceTotal++;
    }
    renderDice();
    if (stackFeedback) {
      stackFeedback.textContent =
        'Se ejecutó 1 + random.nextInt(6) ' + n + ' veces (total: ' + diceTotal +
        '). Observa cómo cada cara tiende a ~16.7% (distribución uniforme).';
      stackFeedback.className = 'lab-feedback lab-feedback--success';
    }
  }

  const btnRoll60 = document.getElementById('btn-roll-60');
  const btnRoll6000 = document.getElementById('btn-roll-6000');
  const btnRollReset = document.getElementById('btn-roll-reset');

  if (btnRoll60) btnRoll60.addEventListener('click', function () { rollDice(60); });
  if (btnRoll6000) btnRoll6000.addEventListener('click', function () { rollDice(6000); });
  if (btnRollReset) {
    btnRollReset.addEventListener('click', function () {
      for (let i = 0; i < 6; i++) diceCounts[i] = 0;
      diceTotal = 0;
      renderDice();
    });
  }
  renderDice();

  // ===== 5. Interactive Lab #2 (Cap. 10): Polymorphism & PorPagar[] Simulator =====
  const polyPool = [
    { kind: 'Factura', label: 'Factura #01234 (Asiento)', detail: '2 uds × $375.00', pay: function () { return 2 * 375; } },
    { kind: 'EmpleadoAsalariado', label: 'Ana Gómez', detail: 'Salario semanal fijo $800.00', pay: function () { return 800; } },
    { kind: 'EmpleadoPorHoras', label: 'Karen Price', detail: '45 h × $16.75 (5 h extras × 1.5)', pay: function () { return 40 * 16.75 + 5 * 16.75 * 1.5; } },
    { kind: 'EmpleadoPorComision', label: 'Sue Jones', detail: 'Ventas $10,000 × 6%', pay: function () { return 10000 * 0.06; } },
    { kind: 'EmpleadoBaseMasComision', label: 'Bob Lewis', detail: 'Base $300 + ($5,000 × 4%)', base: 300, bonusApplied: false, pay: function () { return this.base + 5000 * 0.04; } }
  ];

  let polyItems = [];
  let polyTimer = null;

  const polyListEl = document.getElementById('poly-list');
  const polyLogEl = document.getElementById('poly-log');
  const polyCountEl = document.getElementById('poly-count');
  const polyTotalEl = document.getElementById('poly-total');
  const polyFeedbackEl = document.getElementById('cap10-lab-feedback');
  const polySelectEl = document.getElementById('poly-type-select');

  function formatMoney(v) {
    return '$' + v.toLocaleString('en-US', { minimumFractionDigits: 2, maximumFractionDigits: 2 });
  }

  function resetPolyDefault() {
    if (polyTimer) {
      clearTimeout(polyTimer);
      polyTimer = null;
    }
    polyItems = polyPool.map(function (item) {
      return Object.assign({}, item, { bonusApplied: false, base: item.base || 0 });
    });
    renderPoly(-1);
    if (polyLogEl) {
      polyLogEl.textContent = '// Arreglo PorPagar[] listo con 5 objetos heterogéneos.\n// Pulsa "Ejecutar Polimorfismo" para ver el enlace dinámico paso a paso.';
    }
    if (polyFeedbackEl) {
      polyFeedbackEl.textContent = 'Todos implementan PorPagar: Java decidirá en tiempo de ejecución qué obtenerMontoPago() invocar.';
      polyFeedbackEl.className = 'lab-feedback';
    }
  }

  function renderPoly(activeIdx) {
    if (!polyListEl) return;
    polyListEl.innerHTML = '';
    let sum = 0;
    polyItems.forEach(function (item, idx) {
      const val = item.pay();
      sum += val;
      const card = document.createElement('div');
      card.className = 'poly-card' +
        (idx === activeIdx ? ' is-running' : '') +
        (item.bonusApplied ? ' is-downcast' : '');
      card.innerHTML =
        '<div>' +
          '<div class="poly-card__type">[' + idx + '] ' + item.kind + '</div>' +
          '<div class="poly-card__meta">' + item.label + ' · ' + item.detail + (item.bonusApplied ? ' (+10% base!)' : '') + '</div>' +
        '</div>' +
        '<div class="poly-card__pay">' + formatMoney(val) + '</div>';
      polyListEl.appendChild(card);
    });
    if (polyCountEl) polyCountEl.textContent = String(polyItems.length);
    if (polyTotalEl) polyTotalEl.textContent = formatMoney(sum);
  }

  function addPolyItem() {
    if (!polySelectEl) return;
    const kind = polySelectEl.value;
    const templates = {
      Factura: { kind: 'Factura', label: 'Factura #56789 (Llanta)', detail: '4 uds × $79.95', pay: function () { return 4 * 79.95; } },
      EmpleadoAsalariado: { kind: 'EmpleadoAsalariado', label: 'Carlos Ruiz', detail: 'Salario semanal $950.00', pay: function () { return 950; } },
      EmpleadoPorHoras: { kind: 'EmpleadoPorHoras', label: 'Laura Díaz', detail: '42 h × $20.00 (2 h extras)', pay: function () { return 40 * 20 + 2 * 20 * 1.5; } },
      EmpleadoPorComision: { kind: 'EmpleadoPorComision', label: 'Mateo Gil', detail: 'Ventas $8,500 × 8%', pay: function () { return 8500 * 0.08; } },
      EmpleadoBaseMasComision: { kind: 'EmpleadoBaseMasComision', label: 'Sofía Mora', detail: 'Base $400 + ($6,000 × 5%)', base: 400, bonusApplied: false, pay: function () { return this.base + 6000 * 0.05; } }
    };
    const tpl = templates[kind];
    if (!tpl) return;
    if (polyItems.length >= 8) {
      if (polyFeedbackEl) {
        polyFeedbackEl.textContent = 'Límite de 8 objetos en el simulador para mantener lectura clara. Pulsa Reiniciar si deseas empezar de nuevo.';
        polyFeedbackEl.className = 'lab-feedback lab-feedback--warn';
      }
      return;
    }
    polyItems.push(Object.assign({}, tpl));
    renderPoly(-1);
    if (polyFeedbackEl) {
      polyFeedbackEl.textContent = 'Agregado ' + tpl.kind + ' al arreglo PorPagar[]. Tipo compilado: PorPagar · Tipo real: ' + tpl.kind + '.';
      polyFeedbackEl.className = 'lab-feedback lab-feedback--success';
    }
  }

  function runPolymorphismDemo() {
    if (polyTimer) {
      clearTimeout(polyTimer);
      polyTimer = null;
    }
    if (!polyItems.length) return;
    if (polyLogEl) {
      polyLogEl.textContent = 'for (PorPagar actual : objetosPorPagar) {\n';
    }
    let idx = 0;
    let total = 0;

    function step() {
      if (idx >= polyItems.length) {
        if (polyLogEl) {
          polyLogEl.textContent += '}\n// Total procesado polimórficamente: ' + formatMoney(total);
          polyLogEl.scrollTop = polyLogEl.scrollHeight;
        }
        renderPoly(-1);
        if (polyFeedbackEl) {
          polyFeedbackEl.textContent = 'Despacho polimórfico completado: un solo ciclo for procesó ' + polyItems.length + ' objetos distintos sin if/switch por tipo.';
          polyFeedbackEl.className = 'lab-feedback lab-feedback--success';
        }
        polyTimer = null;
        return;
      }

      const item = polyItems[idx];
      let note = '';
      if (item.kind === 'EmpleadoBaseMasComision' && !item.bonusApplied) {
        item.base = Number((item.base * 1.1).toFixed(2));
        item.bonusApplied = true;
        note = '\n    -> instanceof EmpleadoBaseMasComision == true! Downcast +10% salarioBase (' + formatMoney(item.base) + ')';
      }
      const pago = item.pay();
      total += pago;
      renderPoly(idx);

      if (polyLogEl) {
        polyLogEl.textContent +=
          '  [' + idx + '] ' + item.kind + '.obtenerMontoPago() -> ' + formatMoney(pago) +
          '  (' + item.label + ')' + note + '\n';
        polyLogEl.scrollTop = polyLogEl.scrollHeight;
      }
      if (polyFeedbackEl) {
        polyFeedbackEl.textContent =
          'Enlace dinámico en [' + idx + ']: actual.obtenerMontoPago() resuelve a ' + item.kind + ' = ' + formatMoney(pago);
        polyFeedbackEl.className = 'lab-feedback lab-feedback--success';
      }

      idx++;
      polyTimer = setTimeout(step, 750);
    }

    step();
  }

  const btnPolyAdd = document.getElementById('btn-poly-add');
  const btnPolyRun = document.getElementById('btn-poly-run');
  const btnPolyReset = document.getElementById('btn-poly-reset');

  if (btnPolyAdd) btnPolyAdd.addEventListener('click', addPolyItem);
  if (btnPolyRun) btnPolyRun.addEventListener('click', runPolymorphismDemo);
  if (btnPolyReset) btnPolyReset.addEventListener('click', resetPolyDefault);

  resetPolyDefault();

  // ===== 6. Interactive Lab #3 (Cap. 11): Functional Streams Pipeline (Java 26) =====
  const streamDataset = [
    { nombre: 'Ana Gómez', depto: 'Ingeniería', salario: 3200 },
    { nombre: 'Luis Pérez', depto: 'Soporte', salario: 1900 },
    { nombre: 'Sofía Mora', depto: 'Ingeniería', salario: 4100 },
    { nombre: 'Carlos Ruiz', depto: 'Datos', salario: 2800 },
    { nombre: 'Mateo Gil', depto: 'Datos', salario: 2300 },
    { nombre: 'Laura Díaz', depto: 'Producto', salario: 3500 }
  ];

  const streamMinEl = document.getElementById('stream-min-select');
  const streamBonusEl = document.getElementById('stream-bonus-select');
  const streamSortEl = document.getElementById('stream-sort-select');
  const streamResultEl = document.getElementById('stream-results');
  const streamCodeEl = document.getElementById('stream-code-out');
  const streamCountEl = document.getElementById('stream-count');
  const streamSumEl = document.getElementById('stream-sum');
  const streamFeedbackEl = document.getElementById('cap11-lab-feedback');

  function updateStreamLab() {
    if (!streamMinEl || !streamBonusEl || !streamSortEl) return;
    const minSal = Number(streamMinEl.value);
    const bonusPct = Number(streamBonusEl.value);
    const sortMode = streamSortEl.value;
    const factor = 1 + bonusPct / 100;

    const filtered = streamDataset
      .filter(function (e) { return e.salario >= minSal; })
      .map(function (e) {
        return {
          nombre: e.nombre,
          depto: e.depto,
          salarioFinal: Number((e.salario * factor).toFixed(2))
        };
      });

    if (sortMode === 'salarioDesc') {
      filtered.sort(function (a, b) { return b.salarioFinal - a.salarioFinal; });
    } else {
      filtered.sort(function (a, b) { return a.nombre.localeCompare(b.nombre, 'es'); });
    }

    const total = filtered.reduce(function (acc, item) { return acc + item.salarioFinal; }, 0);

    if (streamCountEl) streamCountEl.textContent = String(filtered.length);
    if (streamSumEl) streamSumEl.textContent = formatMoney(total);

    if (streamResultEl) {
      streamResultEl.innerHTML = '';
      if (!filtered.length) {
        streamResultEl.innerHTML = '<div class="stream-empty">Ningún empleado cumple el Predicate (lista vacía, sin NullPointerException).</div>';
      } else {
        filtered.forEach(function (item) {
          const row = document.createElement('div');
          row.className = 'stream-chip';
          row.innerHTML =
            '<span><strong>' + item.nombre + '</strong> <span class="stream-chip__dept">(' + item.depto + ')</span></span>' +
            '<span class="stream-chip__val">' + formatMoney(item.salarioFinal) + '</span>';
          streamResultEl.appendChild(row);
        });
      }
    }

    const comparatorStr = sortMode === 'salarioDesc'
      ? 'Comparator\n        .comparingDouble(EmpleadoRecord::salario)\n        .reversed()'
      : 'Comparator.comparing(EmpleadoRecord::nombre)';

    if (streamCodeEl) {
      streamCodeEl.textContent =
        'var resultado = equipo.stream()\n' +
        '    .filter(e -> e.salario() >= ' + minSal + ')\n' +
        '    .map(e -> new EmpleadoRecord(\n' +
        '        e.nombre(), e.departamento(),\n' +
        '        e.salario() * ' + factor.toFixed(2) + '))\n' +
        '    .sorted(' + comparatorStr + ')\n' +
        '    .toList(); // Java 16–26 lista inmutable\n\n' +
        '// Elementos: ' + filtered.length + ' | Suma total: ' + formatMoney(total);
    }

    if (streamFeedbackEl) {
      streamFeedbackEl.textContent =
        'Pipeline inmutable: la lista original de 6 empleados NO fue modificada; Streams produjo una nueva lista con ' +
        filtered.length + ' resultado(s).';
      streamFeedbackEl.className = 'lab-feedback lab-feedback--success';
    }
  }

  [streamMinEl, streamBonusEl, streamSortEl].forEach(function (el) {
    if (el) el.addEventListener('change', updateStreamLab);
  });
  updateStreamLab();

  // ===== 7. Quiz Diagnóstico Inicial de Java 26 =====
  const JAVA_QUESTIONS = [
    {
      topic: 'TEMA 1 · JVM Y COMPILACIÓN',
      chapterRef: 'Cap. 1',
      text: 'Al compilar un archivo MiPrograma.java con javac, ¿qué genera el compilador y quién lo ejecuta?',
      options: [
        { key: 'A', label: 'Genera bytecode (.class) que luego ejecuta la JVM (Java Virtual Machine).' },
        { key: 'B', label: 'Genera un archivo .exe exclusivo para Windows.' },
        { key: 'C', label: 'Lo convierte directamente a HTML para el navegador.' },
        { key: 'D', label: 'Aún no lo sé / Es mi primer acercamiento a Java.', unsure: true }
      ],
      correct: 0,
      explain: 'javac compila tu código fuente (.java) a bytecode portátil (.class), y la JVM lo ejecuta en cualquier sistema operativo.'
    },
    {
      topic: 'TEMA 2 · PRIMITIVOS VS. REFERENCIAS',
      chapterRef: 'Cap. 2–3',
      text: 'Si comparas dos objetos String distintos con == en lugar de .equals(), ¿qué estás comparando realmente?',
      options: [
        { key: 'A', label: 'El texto carácter por carácter sin importar mayúsculas.' },
        { key: 'B', label: 'Si apuntan a la misma dirección en memoria (referencia), no su contenido.' },
        { key: 'C', label: 'La longitud de ambas cadenas.' },
        { key: 'D', label: 'No estoy seguro/a de la diferencia todavía.', unsure: true }
      ],
      correct: 1,
      explain: 'En Java, == compara referencias cuando se trata de objetos. Para comparar el contenido de un String siempre usa .equals().'
    },
    {
      topic: 'TEMA 3 · ENCAPSULAMIENTO (POO)',
      chapterRef: 'Cap. 3 y 8',
      text: '¿Por qué declaramos los atributos de una clase como private y los modificamos mediante constructores o métodos?',
      options: [
        { key: 'A', label: 'Para que el programa compile más rápido.' },
        { key: 'B', label: 'Para proteger la integridad de los datos y validar reglas antes de cambiar el estado.' },
        { key: 'C', label: 'Porque Java prohíbe declarar atributos public.' },
        { key: 'D', label: 'Todavía no tengo claro el encapsulamiento.', unsure: true }
      ],
      correct: 1,
      explain: 'El encapsulamiento evita estados corruptos (como un saldo negativo) y centraliza las validaciones en un solo lugar.'
    },
    {
      topic: 'TEMA 4 · POLIMORFISMO E INTERFACES',
      chapterRef: 'Cap. 10',
      text: 'Tienes un arreglo PorPagar[] que mezcla objetos Factura y Empleado. Al llamar elemento.obtenerMontoPago(), ¿cómo decide Java qué método ejecutar?',
      options: [
        { key: 'A', label: 'Siempre ejecuta el primer método que encuentre en el proyecto.' },
        { key: 'B', label: 'Mediante enlace dinámico en tiempo de ejecución según el tipo real del objeto.' },
        { key: 'C', label: 'No se puede mezclar Factura y Empleado en un mismo arreglo.' },
        { key: 'D', label: 'No conozco bien el polimorfismo todavía.', unsure: true }
      ],
      correct: 1,
      explain: 'Si ambas clases implementan la interfaz PorPagar, el polimorfismo despacha automáticamente la implementación de cada objeto real.'
    },
    {
      topic: 'TEMA 5 · MANEJO DE EXCEPCIONES',
      chapterRef: 'Cap. 12',
      text: '¿Para qué sirve un bloque try { ... } catch (...) { ... } en Java?',
      options: [
        { key: 'A', label: 'Para repetir un ciclo un número fijo de veces.' },
        { key: 'B', label: 'Para atrapar errores en tiempo de ejecución y manejarlos sin que el programa colapse.' },
        { key: 'C', label: 'Para crear copias automáticas de un arreglo.' },
        { key: 'D', label: 'Nunca he trabajado con try/catch.', unsure: true }
      ],
      correct: 1,
      explain: 'El manejo de excepciones separa la lógica normal del tratamiento de errores (entradas inválidas, archivos faltantes, reglas de negocio).'
    },
    {
      topic: 'TEMA 6 · JAVA 26 MODERNO (RECORD)',
      chapterRef: 'Cap. 11–12',
      text: '¿Qué ventaja principal ofrece declarar un record en Java moderno (Java 16–26)?',
      options: [
        { key: 'A', label: 'Permite guardar datos directamente en una base de datos SQL sin código.' },
        { key: 'B', label: 'Define en una sola línea una clase inmutable con constructor, accesores, equals, hashCode y toString.' },
        { key: 'C', label: 'Reemplaza a los bucles for y while.' },
        { key: 'D', label: 'Aún no conozco los records de Java.', unsure: true }
      ],
      correct: 1,
      explain: 'Un record elimina decenas de líneas repetitivas para modelar datos inmutables (DTOs, facturas, eventos) y admite validación en su constructor compacto.'
    }
  ];

  function escapeQuizHtml(text) {
    return String(text)
      .replace(/&/g, '&amp;')
      .replace(/</g, '&lt;')
      .replace(/>/g, '&gt;')
      .replace(/"/g, '&quot;');
  }

  const jQuizStage = document.getElementById('jquiz-stage');
  const jQuizStepEl = document.getElementById('jquiz-step-label');
  const jQuizDotsEl = document.getElementById('jquiz-dots');
  const jQuizModeBtn = document.getElementById('jquiz-mode-btn');
  const jQuizResetBtn = document.getElementById('jquiz-reset-btn');

  if (jQuizStage && jQuizStepEl && jQuizDotsEl) {
    let jqIdx = 0;
    let jqSummary = false;
    let jqProjector = false;
    let jqAnswers = JAVA_QUESTIONS.map(function () { return null; });
    let jqRevealed = JAVA_QUESTIONS.map(function () { return false; });

    function countJavaCorrect() {
      let c = 0;
      JAVA_QUESTIONS.forEach(function (q, i) {
        if (jqRevealed[i] && jqAnswers[i] === q.correct) c += 1;
      });
      return c;
    }

    function renderJavaDots() {
      jQuizDotsEl.innerHTML = '';
      JAVA_QUESTIONS.forEach(function (q, i) {
        const dot = document.createElement('button');
        dot.type = 'button';
        dot.className = 'quiz-dot';
        dot.setAttribute('aria-label', 'Ir a pregunta ' + (i + 1));
        if (!jqSummary && i === jqIdx) dot.classList.add('is-current');
        if (jqRevealed[i] && jqAnswers[i] !== null) {
          if (jqAnswers[i] === q.correct) dot.classList.add('is-correct');
          else if (q.options[jqAnswers[i]].unsure) dot.classList.add('is-unsure');
          else dot.classList.add('is-wrong');
        }
        dot.addEventListener('click', function () {
          jqSummary = false;
          jqIdx = i;
          renderJavaQuiz();
        });
        jQuizDotsEl.appendChild(dot);
      });
    }

    function renderJavaSummary() {
      JAVA_QUESTIONS.forEach(function (q, i) {
        if (jqAnswers[i] !== null) jqRevealed[i] = true;
      });
      const score = countJavaCorrect();
      const answered = jqAnswers.filter(function (a) { return a !== null; }).length;

      let level = 'Nivel Inicial · Fundamentos';
      let note = 'Excelente momento para construir bases sólidas desde el Capítulo 1 paso a paso en IntelliJ IDEA.';
      if (score >= 5) {
        level = 'Nivel Sólido · Java Moderno';
        note = 'Tienes gran dominio de las bases. Aprovecha al máximo los laboratorios, Cap. 11 (Streams), Cap. 12 (Excepciones y record) y los 5 retos.';
      } else if (score >= 3) {
        level = 'Nivel Intermedio · En Progreso';
        note = 'Ya manejas conceptos clave de POO. Refuerza especialmente polimorfismo, manejo de excepciones y records.';
      }

      jQuizStepEl.textContent = 'Diagnóstico Final (' + answered + '/6 respondidas)';
      renderJavaDots();

      let rows = '';
      JAVA_QUESTIONS.forEach(function (q, i) {
        const a = jqAnswers[i];
        let tagText = 'Sin responder';
        let tagClass = 'peach';
        if (a !== null) {
          if (a === q.correct) { tagText = 'Correcta'; tagClass = 'accent'; }
          else if (q.options[a].unsure) { tagText = 'Por ver · ' + q.chapterRef; tagClass = 'peach'; }
          else { tagText = 'Reforzar · ' + q.chapterRef; tagClass = 'primary'; }
        }
        rows +=
          '<div class="quiz-breakdown__item">' +
            '<span>' + escapeQuizHtml((i + 1) + '. ' + q.topic.replace(/^TEMA \d+ · /, '')) + '</span>' +
            '<span class="quiz-breakdown__tag ' + tagClass + '">' + escapeQuizHtml(tagText) + '</span>' +
          '</div>';
      });

      jQuizStage.innerHTML =
        '<div class="quiz-summary">' +
          '<div class="quiz-score-box">' +
            '<span class="quiz-score-num">' + score + ' / ' + JAVA_QUESTIONS.length + '</span>' +
            '<span class="quiz-level-pill">' + escapeQuizHtml(level) + '</span>' +
            '<p class="quiz-score-note">' + escapeQuizHtml(note) + '</p>' +
          '</div>' +
          '<div class="quiz-breakdown">' + rows + '</div>' +
        '</div>' +
        '<div class="quiz-footer">' +
          '<button type="button" class="lab-btn lab-btn--ghost" id="jquiz-back">← Revisar preguntas</button>' +
          '<button type="button" class="lab-btn lab-btn--primary" id="jquiz-go-cap1">Empezar Capítulo 1 →</button>' +
        '</div>';

      const backBtn = document.getElementById('jquiz-back');
      const goCap1Btn = document.getElementById('jquiz-go-cap1');
      if (backBtn) {
        backBtn.addEventListener('click', function () {
          jqSummary = false;
          jqIdx = 0;
          renderJavaQuiz();
        });
      }
      if (goCap1Btn) {
        goCap1Btn.addEventListener('click', function () {
          jumpToSlide(2, 0);
        });
      }
    }

    function renderJavaQuiz() {
      if (jqSummary) {
        renderJavaSummary();
        return;
      }

      const q = JAVA_QUESTIONS[jqIdx];
      const selected = jqAnswers[jqIdx];
      const isRev = jqRevealed[jqIdx];

      jQuizStepEl.textContent = 'Pregunta ' + (jqIdx + 1) + ' de ' + JAVA_QUESTIONS.length;
      renderJavaDots();

      let optsHtml = '';
      q.options.forEach(function (opt, idx) {
        let cls = 'quiz-option';
        if (isRev) {
          if (idx === q.correct) cls += ' is-correct';
          else if (idx === selected && opt.unsure) cls += ' is-unsure';
          else if (idx === selected) cls += ' is-wrong';
        } else if (idx === selected) {
          cls += ' is-selected';
        }
        optsHtml +=
          '<button type="button" class="' + cls + '" data-jopt-idx="' + idx + '">' +
            '<span class="quiz-option__key">' + opt.key + '</span>' +
            '<span>' + escapeQuizHtml(opt.label) + '</span>' +
          '</button>';
      });

      let expClass = 'quiz-explanation';
      let expText = jqProjector
        ? 'Modo Proyector activo: pregunta a la clase, marca la opción votada (opcional) y pulsa "Revelar respuesta".'
        : 'Elige una opción para ver la explicación inmediata. Si aún no viste el tema, marca la opción D con tranquilidad.';

      if (isRev) {
        if (selected === q.correct) {
          expClass += ' is-correct';
          expText = '¡Correcto! ' + q.explain;
        } else if (selected !== null && q.options[selected].unsure) {
          expClass += ' is-unsure';
          expText = '¡Perfecto reconocerlo! Lo trabajaremos a fondo en ' + q.chapterRef + ': ' + q.explain;
        } else if (selected !== null) {
          expClass += ' is-wrong';
          expText = 'Buen punto para repasar (' + q.chapterRef + '): ' + q.explain;
        } else {
          expClass += ' is-correct';
          expText = 'Respuesta correcta (' + q.options[q.correct].key + '): ' + q.explain;
        }
      }

      const isLast = jqIdx === JAVA_QUESTIONS.length - 1;

      jQuizStage.innerHTML =
        '<div class="quiz-question-meta">' +
          '<span>' + escapeQuizHtml(q.topic) + '</span>' +
          '<span>Aciertos: ' + countJavaCorrect() + ' / ' + JAVA_QUESTIONS.length + '</span>' +
        '</div>' +
        '<p class="quiz-question-text">' + escapeQuizHtml(q.text) + '</p>' +
        '<div class="quiz-options">' + optsHtml + '</div>' +
        '<div class="' + expClass + '">' + escapeQuizHtml(expText) + '</div>' +
        '<div class="quiz-footer">' +
          '<div class="toolbar-group">' +
            '<button type="button" class="lab-btn lab-btn--ghost" id="jquiz-prev"' + (jqIdx === 0 ? ' disabled' : '') + '>← Anterior</button>' +
            (jqProjector && !isRev ? '<button type="button" class="lab-btn lab-btn--warm" id="jquiz-reveal">Revelar respuesta</button>' : '') +
          '</div>' +
          '<div class="toolbar-group">' +
            '<button type="button" class="lab-btn lab-btn--primary" id="jquiz-next">' + (isLast ? 'Ver diagnóstico →' : 'Siguiente →') + '</button>' +
          '</div>' +
        '</div>';

      jQuizStage.querySelectorAll('[data-jopt-idx]').forEach(function (btn) {
        btn.addEventListener('click', function () {
          jqAnswers[jqIdx] = Number(btn.dataset.joptIdx);
          if (!jqProjector) jqRevealed[jqIdx] = true;
          renderJavaQuiz();
        });
      });

      const prevBtn = document.getElementById('jquiz-prev');
      const revealBtn = document.getElementById('jquiz-reveal');
      const nextBtn = document.getElementById('jquiz-next');

      if (prevBtn) {
        prevBtn.addEventListener('click', function () {
          if (jqIdx > 0) { jqIdx -= 1; renderJavaQuiz(); }
        });
      }
      if (revealBtn) {
        revealBtn.addEventListener('click', function () {
          jqRevealed[jqIdx] = true;
          renderJavaQuiz();
        });
      }
      if (nextBtn) {
        nextBtn.addEventListener('click', function () {
          if (jqIdx < JAVA_QUESTIONS.length - 1) jqIdx += 1;
          else jqSummary = true;
          renderJavaQuiz();
        });
      }
    }

    if (jQuizModeBtn) {
      jQuizModeBtn.addEventListener('click', function () {
        jqProjector = !jqProjector;
        jQuizModeBtn.setAttribute('aria-pressed', String(jqProjector));
        jQuizModeBtn.textContent = jqProjector ? 'Modo: Proyector (Clase)' : 'Modo: Autoevaluación';
        jQuizModeBtn.className = jqProjector ? 'lab-btn lab-btn--warm' : 'lab-btn lab-btn--ghost';
        renderJavaQuiz();
      });
    }

    if (jQuizResetBtn) {
      jQuizResetBtn.addEventListener('click', function () {
        jqIdx = 0;
        jqSummary = false;
        jqAnswers = JAVA_QUESTIONS.map(function () { return null; });
        jqRevealed = JAVA_QUESTIONS.map(function () { return false; });
        renderJavaQuiz();
      });
    }

    renderJavaQuiz();
  }
})();
