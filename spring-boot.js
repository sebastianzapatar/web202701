(function () {
  'use strict';

  const CHAPTERS = [
    { h: 0, num: '00', title: 'Portada', sub: 'Spring Boot · API REST · En memoria' },
    { h: 1, num: '01', title: '¿Qué es una API?', sub: 'La abeja y la flor · por qué usarla · ventajas y desventajas' },
    { h: 2, num: '02', title: 'REST y HTTP', sub: 'Métodos, códigos de estado, JSON, REST vs. GraphQL y Lab' },
    { h: 3, num: '03', title: 'Spring Boot', sub: 'Qué es y por qué usarlo' },
    { h: 4, num: '04', title: 'Arquitectura por Capas', sub: 'Modelo, controlador, servicio, repositorio e inyección de dependencias' },
    { h: 5, num: '05', title: 'Records y Lombok', sub: 'Qué es un record, por qué en DTOs, Lombok y ejemplos' },
    { h: 6, num: '06', title: 'Spring Initializr', sub: 'start.spring.io con Gradle, dependencias, build.gradle y application.yml' },
    { h: 7, num: '07', title: 'mvnrepository.com', sub: 'Maven Central, SpringDoc y versiones en Gradle' },
    { h: 8, num: '08', title: 'Ejemplo: API del Jardín', sub: 'Dependencias, UML, capas en código, excepción y manejador central, ejecutar' },
    { h: 9, num: 'FIN', title: 'Cierre', sub: 'Ejecutar jardin-api y volver al repaso POO' }
  ];

  // ===== 1. Reveal.js (misma configuración responsive que index.html) =====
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
      Reveal.configure({ disableLayout: e.matches, center: !e.matches });
      if (!e.matches) Reveal.layout();
    };

    if (typeof mobileQuery.addEventListener === 'function') {
      mobileQuery.addEventListener('change', syncRevealViewport);
    } else if (typeof mobileQuery.addListener === 'function') {
      mobileQuery.addListener(syncRevealViewport);
    }
  } else {
    document.body.classList.add('reveal-offline');
  }

  // ===== 2. HUD e índice de módulos =====
  const hudChapterEl = document.getElementById('hud-chapter-label');
  const hudPosEl = document.getElementById('hud-slide-pos');
  const drawer = document.getElementById('chapter-drawer');
  const drawerList = document.getElementById('chapter-drawer-list');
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
      if (topSections[h]) topSections[h].scrollIntoView({ behavior: 'smooth' });
    }
    if (drawer && drawer.open) drawer.close();
  }

  function escapeHtml(text) {
    return String(text)
      .replace(/&/g, '&amp;')
      .replace(/</g, '&lt;')
      .replace(/>/g, '&gt;')
      .replace(/"/g, '&quot;');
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
            '<span class="drawer-item__title">' + escapeHtml(ch.title) + '</span>' +
            '<span class="drawer-item__sub">' + escapeHtml(ch.sub) + '</span>' +
          '</span>' +
        '</span>' +
        '<span class="drawer-item__count">' + count + (count === 1 ? ' slide' : ' slides') + '</span>';
      btn.addEventListener('click', function () { jumpToSlide(ch.h, 0); });
      drawerList.appendChild(btn);
    });
  }

  function updateHud() {
    const indices = hasReveal ? Reveal.getIndices() : { h: 0, v: 0 };
    const ch = CHAPTERS[indices.h] || CHAPTERS[0];
    const totalV = getSlideCountForH(indices.h);
    if (hudChapterEl) {
      hudChapterEl.textContent = ch.num === '00' || ch.num === 'FIN'
        ? ch.title
        : 'Mód. ' + parseInt(ch.num, 10) + ' · ' + ch.title;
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

  document.querySelectorAll('[data-open-drawer]').forEach(function (btn) {
    btn.addEventListener('click', openDrawer);
  });

  if (closeDrawerBtn && drawer) {
    closeDrawerBtn.addEventListener('click', function () { drawer.close(); });
    drawer.addEventListener('click', function (e) {
      const rect = drawer.getBoundingClientRect();
      const inside = e.clientX >= rect.left && e.clientX <= rect.right &&
        e.clientY >= rect.top && e.clientY <= rect.bottom;
      if (!inside) drawer.close();
    });
  }

  document.querySelectorAll('[data-jump-h]').forEach(function (el) {
    el.addEventListener('click', function () {
      jumpToSlide(Number(el.dataset.jumpH || 0), Number(el.dataset.jumpV || 0));
    });
  });

  document.addEventListener('keydown', function (e) {
    const tag = (e.target && e.target.tagName) || '';
    if (tag === 'INPUT' || tag === 'TEXTAREA' || tag === 'SELECT') return;
    if ((e.key === 'm' || e.key === 'M') && !e.metaKey && !e.ctrlKey && !e.altKey) {
      e.preventDefault();
      if (drawer && drawer.open) drawer.close(); else openDrawer();
    }
  });

  buildDrawer();
  updateHud();
  if (hasReveal) {
    Reveal.on('ready', updateHud);
    Reveal.on('slidechanged', updateHud);
  }

  // ===== 3. Botón Copiar en tarjetas de código =====
  document.querySelectorAll('.code-card').forEach(function (card) {
    const bar = card.querySelector('.code-card__bar');
    const codeEl = card.querySelector('pre code');
    if (!bar || !codeEl) return;
    const btn = document.createElement('button');
    btn.type = 'button';
    btn.className = 'copy-btn';
    btn.setAttribute('aria-label', 'Copiar código');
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

  // ===== 4. Laboratorio: la abeja visita el jardín =====
  // Simula en el navegador EXACTAMENTE las reglas de ejemplos-spring/jardin-api:
  // mismas rutas, mismas validaciones, mismos códigos y mensajes.
  const methodEl = document.getElementById('garden-method');
  const pathEl = document.getElementById('garden-path');
  const bodyEl = document.getElementById('garden-body');
  const sendBtn = document.getElementById('garden-send');
  const resetBtn = document.getElementById('garden-reset');
  const feedbackEl = document.getElementById('garden-feedback');
  const logEl = document.getElementById('garden-log');
  const listEl = document.getElementById('garden-list');
  const countEl = document.getElementById('garden-count');
  const totalEl = document.getElementById('garden-total');
  const nectarEl = document.getElementById('garden-nectar');

  if (!methodEl || !pathEl || !bodyEl || !sendBtn || !logEl || !listEl) return;

  const BASE = 'http://localhost:8080';
  const NECTAR_ESCALA = 50; // ml que llenan la barra

  const PRESETS = [
    { method: 'GET', path: '/api/flores', body: '' },
    { method: 'GET', path: '/api/flores/1', body: '' },
    { method: 'GET', path: '/api/flores/99', body: '' },
    { method: 'POST', path: '/api/flores', body: '{"nombre":"Margarita","color":"blanco","nectarMl":15}' },
    { method: 'POST', path: '/api/flores', body: '{"nombre":"","color":"azul","nectarMl":-3}' },
    { method: 'POST', path: '/api/flores/1/visitas', body: '{"ml":5}' },
    { method: 'POST', path: '/api/flores/2/visitas', body: '{"ml":10}' },
    { method: 'PUT', path: '/api/flores/3', body: '{"nombre":"Rosa","color":"rosado","nectarMl":25}' },
    { method: 'DELETE', path: '/api/flores/2', body: '' }
  ];

  const STATUS_TEXT = {
    200: 'OK', 201: 'Created', 204: 'No Content', 400: 'Bad Request',
    404: 'Not Found', 405: 'Method Not Allowed', 409: 'Conflict', 415: 'Unsupported Media Type'
  };

  let flores;
  let secuencia;
  let peticiones = 0;
  let resaltado = { id: null, tipo: '' };

  function sembrar() {
    flores = new Map();
    secuencia = 0;
    [['Girasol', 'amarillo', 30], ['Lavanda', 'morado', 8], ['Rosa', 'rojo', 20]].forEach(function (f) {
      secuencia += 1;
      flores.set(secuencia, { id: secuencia, nombre: f[0], color: f[1], nectarMl: f[2] });
    });
  }

  function listarFlores() {
    return Array.from(flores.values()).sort(function (a, b) { return a.id - b.id; });
  }

  // Mismo formato que ManejadorErrores (ProblemDetail): detail, status, title y codigo.
  // Los errores propios de Spring (405, ruta inexistente) no llevan "codigo".
  function errorBody(status, title, detail, codigo, extra) {
    const body = { detail: detail, status: status, title: title };
    if (codigo) body.codigo = codigo;
    if (extra) Object.keys(extra).forEach(function (k) { body[k] = extra[k]; });
    return body;
  }

  function parseJson(raw) {
    try {
      const value = JSON.parse(raw);
      if (value === null || typeof value !== 'object' || Array.isArray(value)) return { ok: false };
      return { ok: true, value: value };
    } catch (err) {
      return { ok: false };
    }
  }

  function esEntero(v) {
    return typeof v === 'number' && Number.isInteger(v);
  }

  // Mismas reglas que FlorRequest: @NotBlank nombre (máx 40), @NotBlank color, @PositiveOrZero nectarMl
  function validarFlor(data) {
    const errores = [];
    const nombre = typeof data.nombre === 'string' ? data.nombre : '';
    const color = typeof data.color === 'string' ? data.color : '';
    if (nombre.trim() === '') errores.push({ field: 'nombre', defaultMessage: 'El nombre es obligatorio' });
    else if (nombre.length > 40) errores.push({ field: 'nombre', defaultMessage: 'El nombre admite máximo 40 caracteres' });
    if (color.trim() === '') errores.push({ field: 'color', defaultMessage: 'El color es obligatorio' });
    const nectar = data.nectarMl === undefined ? 0 : data.nectarMl; // int primitivo → 0 por defecto
    if (!esEntero(nectar)) errores.push({ field: 'nectarMl', defaultMessage: 'Debe ser un número entero' });
    else if (nectar < 0) errores.push({ field: 'nectarMl', defaultMessage: 'El néctar no puede ser negativo' });
    return { errores: errores, flor: { nombre: nombre, color: color, nectarMl: nectar } };
  }

  // Mismas reglas que VisitaRequest: @Positive @Max(10) ml
  function validarVisita(data) {
    const ml = data.ml === undefined ? 0 : data.ml;
    if (!esEntero(ml)) return { errores: [{ field: 'ml', defaultMessage: 'Debe ser un número entero' }] };
    if (ml <= 0) return { errores: [{ field: 'ml', defaultMessage: 'La abeja debe pedir al menos 1 ml' }] };
    if (ml > 10) return { errores: [{ field: 'ml', defaultMessage: 'Una abeja no puede cargar más de 10 ml por visita' }] };
    return { errores: [], ml: ml };
  }

  function validacionFallida(objeto, errores, path) {
    return {
      status: 400,
      body: errorBody(400, 'Datos inválidos', 'La petición tiene ' + errores.length + ' campo(s) con errores',
        'DATOS_INVALIDOS', { errores: errores.reduce(function (m, e) { if (!(e.field in m)) m[e.field] = e.defaultMessage; return m; }, {}) }),
      nota: '@Valid falló antes de entrar al controlador y ManejadorErrores respondió un mensaje por campo: ' +
        errores.map(function (e) { return e.defaultMessage; }).join(' · ') + '.'
    };
  }

  function noEncontrada(id, path) {
    return {
      status: 404,
      body: errorBody(404, 'Flor no encontrada', 'No existe una flor con id ' + id, 'FLOR_NO_ENCONTRADA'),
      nota: 'FlorService lanzó FlorNoEncontradaException (hija de JardinException, tipo NO_ENCONTRADO) y ManejadorErrores la convirtió en 404.'
    };
  }

  function metodoNoPermitido(method, path) {
    return {
      status: 405,
      body: errorBody(405, 'Method Not Allowed', "Method '" + method + "' is not supported."),
      nota: 'La ruta existe, pero el controlador no tiene un @' +
        method.charAt(0) + method.slice(1).toLowerCase() + 'Mapping para ella.'
    };
  }

  // Enrutador: reproduce los @GetMapping/@PostMapping... de FlorController
  function atender(method, rawPath, rawBody) {
    const path = rawPath.split('?')[0].replace(/\/+$/, '') || '/';
    const coleccion = /^\/api\/flores$/;
    const individual = /^\/api\/flores\/(-?\d+)$/;
    const visitas = /^\/api\/flores\/(-?\d+)\/visitas$/;
    const necesitaBody = method === 'POST' || method === 'PUT';
    let datos = null;

    if (necesitaBody && (coleccion.test(path) || individual.test(path) || visitas.test(path))) {
      if (rawBody.trim() === '') {
        return {
          status: 400,
          body: errorBody(400, 'JSON mal formado', 'Revisa la sintaxis del cuerpo: llaves, comillas y comas', 'JSON_MAL_FORMADO'),
          nota: method + ' necesita un cuerpo JSON (@RequestBody) y llegó vacío.'
        };
      }
      const parsed = parseJson(rawBody);
      if (!parsed.ok) {
        return {
          status: 400,
          body: errorBody(400, 'JSON mal formado', 'Revisa la sintaxis del cuerpo: llaves, comillas y comas', 'JSON_MAL_FORMADO'),
          nota: 'Jackson no pudo convertir el texto a objeto Java. Revisa comillas dobles y llaves.'
        };
      }
      datos = parsed.value;
    }

    let m = path.match(coleccion);
    if (m) {
      if (method === 'GET') {
        const lista = listarFlores();
        return { status: 200, body: lista, nota: 'listar() devolvió List<Flor> con ' + lista.length + ' flores → arreglo JSON.' };
      }
      if (method === 'POST') {
        const v = validarFlor(datos);
        if (v.errores.length) return validacionFallida('florRequest', v.errores, path);
        secuencia += 1;
        const nueva = { id: secuencia, nombre: v.flor.nombre, color: v.flor.color, nectarMl: v.flor.nectarMl };
        flores.set(nueva.id, nueva);
        resaltado = { id: nueva.id, tipo: 'new' };
        return {
          status: 201, body: nueva, headers: { Location: BASE + '/api/flores/' + nueva.id },
          nota: 'Flor plantada con id ' + nueva.id + ' (AtomicLong). 201 Created + cabecera Location.'
        };
      }
      return metodoNoPermitido(method, path);
    }

    m = path.match(individual);
    if (m) {
      const id = Number(m[1]);
      if (method === 'GET') {
        if (!flores.has(id)) return noEncontrada(id, path);
        resaltado = { id: id, tipo: 'touched' };
        return { status: 200, body: flores.get(id), nota: 'obtener(' + id + ') encontró la flor en el Map.' };
      }
      if (method === 'PUT') {
        const v = validarFlor(datos);
        if (v.errores.length) return validacionFallida('florRequest', v.errores, path);
        if (!flores.has(id)) return noEncontrada(id, path);
        const actualizada = { id: id, nombre: v.flor.nombre, color: v.flor.color, nectarMl: v.flor.nectarMl };
        flores.set(id, actualizada);
        resaltado = { id: id, tipo: 'touched' };
        return { status: 200, body: actualizada, nota: 'PUT reemplazó TODA la flor ' + id + ' (mismo id, datos nuevos).' };
      }
      if (method === 'DELETE') {
        if (!flores.has(id)) return noEncontrada(id, path);
        const nombre = flores.get(id).nombre;
        flores.delete(id);
        return { status: 204, body: null, nota: nombre + ' fue arrancada del jardín. 204: éxito sin cuerpo.' };
      }
      return metodoNoPermitido(method, path);
    }

    m = path.match(visitas);
    if (m) {
      const id = Number(m[1]);
      if (method !== 'POST') return metodoNoPermitido(method, path);
      const v = validarVisita(datos);
      if (v.errores.length) return validacionFallida('visitaRequest', v.errores, path);
      if (!flores.has(id)) return noEncontrada(id, path);
      const flor = flores.get(id);
      if (v.ml > flor.nectarMl) {
        return {
          status: 409,
          body: errorBody(409, 'Néctar insuficiente', 'La flor ' + flor.nombre + ' solo tiene ' + flor.nectarMl +
            ' ml de néctar y la abeja pidió ' + v.ml + ' ml', 'NECTAR_INSUFICIENTE'),
          nota: 'Regla de negocio en FlorService: NectarInsuficienteException (tipo CONFLICTO) → ManejadorErrores → 409 Conflict.'
        };
      }
      const nueva = { id: flor.id, nombre: flor.nombre, color: flor.color, nectarMl: flor.nectarMl - v.ml };
      flores.set(id, nueva);
      resaltado = { id: id, tipo: 'touched' };
      return {
        status: 200, body: nueva,
        nota: 'La abeja se llevó ' + v.ml + ' ml: ' + flor.nombre + ' pasó de ' + flor.nectarMl + ' a ' + nueva.nectarMl + ' ml.'
      };
    }

    return {
      status: 404,
      body: errorBody(404, 'Not Found', 'No static resource ' + path.replace(/^\//, '') + '.'),
      nota: 'Ningún @RequestMapping coincide con esa ruta. ¿Escribiste /api/flores?'
    };
  }

  function clase(status) {
    if (status >= 500) return 'log-err';
    if (status >= 400) return 'log-warn';
    return 'log-ok';
  }

  function render() {
    const lista = listarFlores();
    listEl.innerHTML = '';
    if (!lista.length) {
      const empty = document.createElement('div');
      empty.className = 'garden-empty';
      empty.textContent = 'El jardín está vacío. Planta una flor con POST /api/flores.';
      listEl.appendChild(empty);
    }
    let total = 0;
    lista.forEach(function (f) {
      total += f.nectarMl;
      const card = document.createElement('div');
      card.className = 'flower-card';
      if (resaltado.id === f.id) card.classList.add(resaltado.tipo === 'new' ? 'is-new' : 'is-touched');
      const pct = Math.max(0, Math.min(100, (f.nectarMl / NECTAR_ESCALA) * 100));
      card.innerHTML =
        '<span class="flower-card__id">#' + f.id + '</span>' +
        '<span><span class="flower-card__name">' + escapeHtml(f.nombre) + '</span> ' +
          '<span class="flower-card__color">· ' + escapeHtml(f.color) + '</span>' +
          '<span class="nectar-track" aria-hidden="true"><span class="nectar-fill" style="width:' + pct + '%;display:block"></span></span>' +
        '</span>' +
        '<span class="flower-card__ml">' + f.nectarMl + ' ml</span>';
      listEl.appendChild(card);
    });
    if (totalEl) totalEl.textContent = String(lista.length);
    if (nectarEl) nectarEl.textContent = total + ' ml';
    if (countEl) countEl.textContent = String(peticiones);
  }

  function escribirLog(method, path, rawBody, res) {
    const lineas = [];
    lineas.push('<span class="log-req">' + escapeHtml(method + ' ' + path + ' HTTP/1.1') + '</span>');
    if (method === 'POST' || method === 'PUT') {
      lineas.push('<span class="log-dim">Content-Type: application/json</span>');
      if (rawBody.trim()) lineas.push('<span class="log-dim">' + escapeHtml(rawBody.trim()) + '</span>');
    }
    lineas.push('');
    lineas.push('<span class="' + clase(res.status) + '">HTTP/1.1 ' + res.status + ' ' + STATUS_TEXT[res.status] + '</span>');
    if (res.status >= 400) lineas.push('<span class="log-dim">Content-Type: application/problem+json</span>');
    if (res.headers) {
      Object.keys(res.headers).forEach(function (k) {
        lineas.push('<span class="log-dim">' + escapeHtml(k + ': ' + res.headers[k]) + '</span>');
      });
    }
    if (res.body !== null && res.body !== undefined) {
      lineas.push(escapeHtml(JSON.stringify(res.body, null, 2)));
    }
    logEl.innerHTML = lineas.join('\n');
    logEl.scrollTop = 0;
  }

  function enviar() {
    const method = methodEl.value;
    const path = pathEl.value.trim() || '/';
    const rawBody = (method === 'POST' || method === 'PUT') ? bodyEl.value : '';
    resaltado = { id: null, tipo: '' };
    peticiones += 1;
    const res = atender(method, path, rawBody);
    escribirLog(method, path, rawBody, res);
    render();
    if (feedbackEl) {
      feedbackEl.classList.remove('lab-feedback--success', 'lab-feedback--warn');
      feedbackEl.classList.add(res.status < 400 ? 'lab-feedback--success' : 'lab-feedback--warn');
      feedbackEl.textContent = res.status + ' ' + STATUS_TEXT[res.status] + ' · ' + res.nota;
    }
  }

  function syncBodyState() {
    const conBody = methodEl.value === 'POST' || methodEl.value === 'PUT';
    bodyEl.disabled = !conBody;
    bodyEl.placeholder = conBody ? '{"nombre":"Margarita","color":"blanco","nectarMl":15}' : 'GET y DELETE no llevan cuerpo';
  }

  function cargarPreset(i) {
    const p = PRESETS[i];
    if (!p) return;
    methodEl.value = p.method;
    pathEl.value = p.path;
    bodyEl.value = p.body;
    syncBodyState();
  }

  function reiniciar() {
    sembrar();
    peticiones = 0;
    resaltado = { id: null, tipo: '' };
    logEl.innerHTML = '<span class="log-dim">// El jardín se reinició: es lo mismo que detener y volver a\n' +
      '// arrancar jardin-api. Los datos en memoria (RAM) se pierden\n' +
      '// y el constructor de FlorRepositoryEnMemoria vuelve a sembrar las\n' +
      '// flores de application.yml: Girasol (30 ml), Lavanda (8 ml) y Rosa (20 ml).</span>';
    render();
    if (feedbackEl) {
      feedbackEl.classList.remove('lab-feedback--success', 'lab-feedback--warn');
      feedbackEl.textContent = 'Jardín reiniciado. Elige una petición de ejemplo o escribe la tuya.';
    }
  }

  document.querySelectorAll('[data-preset]').forEach(function (btn) {
    btn.addEventListener('click', function () {
      cargarPreset(Number(btn.dataset.preset));
      enviar();
    });
  });

  methodEl.addEventListener('change', syncBodyState);
  sendBtn.addEventListener('click', enviar);
  if (resetBtn) resetBtn.addEventListener('click', reiniciar);
  pathEl.addEventListener('keydown', function (e) {
    if (e.key === 'Enter') { e.preventDefault(); enviar(); }
  });
  bodyEl.addEventListener('keydown', function (e) {
    if (e.key === 'Enter' && (e.metaKey || e.ctrlKey)) { e.preventDefault(); enviar(); }
  });

  sembrar();
  syncBodyState();
  logEl.innerHTML = '<span class="log-dim">// Aquí verás la petición que envía la abeja\n// y la respuesta HTTP que devuelve el jardín.</span>';
  render();
})();
