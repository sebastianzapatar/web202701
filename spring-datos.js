(function () {
  'use strict';

  const CHAPTERS = [
    { h: 0, num: '00', title: 'Portada', sub: 'Spring Boot · JPA · Relaciones · Mappers · PostgreSQL · .env' },
    { h: 1, num: '01', title: '¿Por qué una Base de Datos?', sub: 'A · La ruta de hoy, la RAM olvida, tablas, SQL y CRUD' },
    { h: 2, num: '02', title: 'JPA, Hibernate y Spring Data', sub: 'A · ORM, la pila hasta el driver, @Entity y por qué no record' },
    { h: 3, num: '03', title: 'Paso 1 · H2', sub: 'B · Initializr, build.gradle, application-h2.yml, ddl-auto y consola H2' },
    { h: 4, num: '04', title: 'Repositorios y Transacciones', sub: 'B · JpaRepository, consultas derivadas, @Query, @Transactional' },
    { h: 5, num: '05', title: 'Relaciones entre Entidades', sub: 'B · UML, tablas, @ManyToOne, @OneToMany, @ManyToMany, N+1 y Lab' },
    { h: 6, num: '06', title: 'Mappers', sub: 'B · Por qué DTOs, mapper manual, MapStruct y código generado' },
    { h: 7, num: '07', title: 'Ordenar y Paginar', sub: 'B · Sort, Pageable, @SortDefault, @PageableDefault, PaginaResponse y Lab' },
    { h: 8, num: '08', title: 'Manejo de Errores', sub: 'B · Excepción central JardinException, @RestControllerAdvice, ProblemDetail y orden' },
    { h: 9, num: '09', title: 'Paso 2 · PostgreSQL', sub: 'C · Perfiles: importancia y uso, Dockerfile, Compose con API + BD y persistencia' },
    { h: 10, num: '10', title: 'Contraseñas en application.yml', sub: 'C · ${DB_PASSWORD}, prioridad de fuentes, .env importado y Lab' },
    { h: 11, num: '11', title: '.env y GitHub', sub: 'C · .env.example, .gitignore, por qué nunca subirlo y Lab' },
    { h: 12, num: '12', title: 'Proyecto jardin-db', sub: 'D · Estructura, ejecutar, pruebas por capa y ejercicios' },
    { h: 13, num: 'FIN', title: 'Cierre', sub: 'Ejecutar jardin-db con H2 y con PostgreSQL' }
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


  // ===== 4. Laboratorio 1: ¿qué valor recibe ${DB_PASSWORD}? =====
  // Misma regla de prioridad que Spring Boot: línea de comandos > variable de entorno
  // > archivo .env (spring.config.import) > valor por defecto del marcador.
  (function precedenceLab() {
    const root = document.getElementById('precedence-lab');
    if (!root) return;
    const logEl = document.getElementById('precedence-log');
    const feedbackEl = document.getElementById('precedence-feedback');
    const toggles = Array.prototype.slice.call(root.querySelectorAll('[data-source]'));

    const SOURCES = {
      cli: { label: 'Línea de comandos  --spring.datasource.password', value: 'desde-cli' },
      env: { label: 'Variable de entorno DB_PASSWORD', value: 'clave-del-servidor' },
      dotenv: { label: 'Archivo .env       DB_PASSWORD', value: 'Clase-Jardin-2027' },
      'yml-default': { label: 'Valor por defecto  ${DB_PASSWORD:admin123}', value: 'admin123' }
    };

    const MESSAGES = {
      cli: '<span><strong class="accent">Gana la línea de comandos.</strong> Sirve para una prueba puntual, pero el comando queda guardado en el historial de la terminal: no la uses con contraseñas reales.</span>',
      env: '<span><strong class="accent">Gana la variable de entorno.</strong> Así se configura en servidores y en la nube, donde no existe un .env. Si en tu equipo también hay .env, su valor se ignora.</span>',
      dotenv: '<span><strong class="accent">Gana el archivo .env.</strong> Es el caso normal en tu equipo: la contraseña vive en un archivo que está en el .gitignore y nunca llega a GitHub.</span>',
      'yml-default': '<span><strong class="primary">Gana el valor por defecto del YAML.</strong> La app arranca... pero la contraseña admin123 está escrita en un archivo que SÍ se sube a GitHub. Por eso los secretos van sin valor por defecto.</span>',
      none: '<span><strong class="primary">Ninguna fuente tiene la variable.</strong> Spring deja el texto literal ${DB_PASSWORD} y PostgreSQL rechaza la conexión: la app no arranca. Crea tu .env con cp .env.example .env.</span>'
    };

    function pad(text, width) {
      let out = text;
      while (out.length < width) out += '.';
      return out;
    }

    function render() {
      let winner = null;
      toggles.forEach(function (input) {
        const on = input.checked;
        if (on && !winner) winner = input.dataset.source;
        input.closest('.source-toggle').classList.toggle('is-on', on);
      });
      toggles.forEach(function (input) {
        input.closest('.source-toggle').classList.toggle('is-winner', input.dataset.source === winner);
      });

      const lines = ['<span class="log-dim">// Spring Boot resolviendo ${DB_PASSWORD} (perfil postgres)</span>'];
      let found = false;
      toggles.forEach(function (input, i) {
        const src = SOURCES[input.dataset.source];
        const head = (i + 1) + '. ' + pad(src.label + ' ', 48) + ' ';
        if (found) {
          lines.push('<span class="log-dim">' + escapeHtml(head) + '(no se consulta)</span>');
        } else if (input.checked) {
          found = true;
          lines.push('<span class="log-ok">' + escapeHtml(head) + '"' + escapeHtml(src.value) + '"  ← GANA</span>');
        } else {
          lines.push('<span class="log-dim">' + escapeHtml(head) + 'no definido</span>');
        }
      });
      lines.push('');
      if (winner) {
        const cls = winner === 'yml-default' ? 'log-warn' : 'log-ok';
        lines.push('<span class="' + cls + '">spring.datasource.password = "' + escapeHtml(SOURCES[winner].value) + '"</span>');
      } else {
        lines.push('<span class="log-err">FATAL: password authentication failed for user "${DB_USERNAME}"</span>');
        lines.push('<span class="log-err">Application run failed</span>');
      }
      logEl.innerHTML = lines.join('\n');

      feedbackEl.innerHTML = MESSAGES[winner || 'none'];
      feedbackEl.classList.toggle('lab-feedback--success', winner === 'env' || winner === 'dotenv');
      feedbackEl.classList.toggle('lab-feedback--warn', !winner || winner === 'yml-default' || winner === 'cli');
    }

    toggles.forEach(function (input) { input.addEventListener('change', render); });
    render();
  })();

  // ===== 5. Laboratorio 2: ¿qué llega a GitHub? =====
  // Modelo simplificado de Git: cada push sube una "foto" de los archivos rastreados.
  // Reglas reales que muestra: .gitignore no saca un archivo ya rastreado (git rm --cached),
  // el historial guarda todo y solo cambiar la contraseña deja inútil la que se filtró.
  (function leakLab() {
    const root = document.getElementById('leak-lab');
    if (!root) return;
    const ignoreEnvEl = document.getElementById('leak-ignore-env');
    const ignoreBuildEl = document.getElementById('leak-ignore-build');
    const ymlEl = document.getElementById('leak-yml');
    const pushBtn = document.getElementById('leak-push');
    const rotateBtn = document.getElementById('leak-rotate');
    const resetBtn = document.getElementById('leak-reset');
    const feedbackEl = document.getElementById('leak-feedback');
    const logEl = document.getElementById('leak-log');
    const historyEl = document.getElementById('leak-history');
    const commitsEl = document.getElementById('leak-commits');
    const exposedEl = document.getElementById('leak-exposed');

    const BASE_FILES = ['.gitignore', '.env.example', 'compose.yaml', 'build.gradle', 'src/…'];
    let state;

    function initialState() {
      return {
        password: 'Clase-Jardin-2027',
        rotations: 0,
        envTracked: false,       // ¿.env ya está en Git?
        envPendingRemoval: false, // git rm --cached ejecutado, falta el commit
        lastEnvPassword: null,   // contraseña que tenía .env en el último commit
        lastYmlMode: null,
        commits: [],
        exposed: [],             // contraseñas que aparecen en el historial
        revoked: []              // contraseñas ya cambiadas (inútiles)
      };
    }

    function hash() {
      return Math.floor(Math.random() * 0xfffffff).toString(16).padStart(7, '0');
    }

    function addExposed(pw) {
      if (state.exposed.indexOf(pw) === -1) state.exposed.push(pw);
    }

    function setFeedback(html, kind) {
      feedbackEl.innerHTML = html;
      feedbackEl.classList.toggle('lab-feedback--success', kind === 'ok');
      feedbackEl.classList.toggle('lab-feedback--warn', kind === 'warn');
    }

    function appendLog(lines) {
      const current = logEl.innerHTML ? logEl.innerHTML + '\n' : '';
      logEl.innerHTML = current + lines.join('\n');
      logEl.scrollTop = logEl.scrollHeight;
    }

    function renderHistory() {
      commitsEl.textContent = String(state.commits.length);
      const activeExposed = state.exposed.filter(function (pw) { return state.revoked.indexOf(pw) === -1; });
      exposedEl.textContent = String(activeExposed.length);
      if (!state.commits.length) {
        historyEl.innerHTML = '<div class="leak-empty">El repositorio en GitHub todavía está vacío.</div>';
        return;
      }
      historyEl.innerHTML = state.commits.slice().reverse().map(function (c) {
        const leakedActive = c.leaks.some(function (l) { return state.revoked.indexOf(l.password) === -1; });
        const cls = c.leaks.length ? (leakedActive ? 'leak-commit--leak' : 'leak-commit--rotated') : 'leak-commit--clean';
        const alerts = c.leaks.map(function (l) {
          const dead = state.revoked.indexOf(l.password) !== -1;
          return '<div class="leak-commit__alert">' + (dead
            ? '<span class="peach">Clave vieja en ' + escapeHtml(l.file) + ':</span> ' + escapeHtml(l.password) + ' (ya no sirve)'
            : '<span class="primary">Secreto expuesto en ' + escapeHtml(l.file) + ':</span> DB_PASSWORD=' + escapeHtml(l.password)) + '</div>';
        }).join('');
        const notes = c.notes.map(function (n) { return '<div class="leak-commit__alert">' + n + '</div>'; }).join('');
        return '<div class="leak-commit ' + cls + '">' +
          '<div class="leak-commit__head"><span>' + c.hash + '</span><span>commit #' + c.num + '</span></div>' +
          '<div class="leak-commit__files">' + c.files.map(escapeHtml).join(' · ') + '</div>' + alerts + notes +
          '</div>';
      }).join('');
    }

    function push() {
      const ignoreEnv = ignoreEnvEl.checked;
      const ignoreBuild = ignoreBuildEl.checked;
      const hardcoded = ymlEl.value === 'hardcoded';
      const num = state.commits.length + 1;
      const files = [];
      const leaks = [];
      const notes = [];

      if (num === 1) BASE_FILES.forEach(function (f) { files.push('+ ' + f); });

      // application-postgres.yml: se sube si es el primer commit o si cambió
      const ymlChanged = state.lastYmlMode !== null && (state.lastYmlMode !== ymlEl.value || (hardcoded && state.lastYmlPassword !== state.password));
      if (num === 1) files.push('+ application-postgres.yml');
      else if (ymlChanged) files.push('M application-postgres.yml');
      if (hardcoded && (num === 1 || ymlChanged)) {
        leaks.push({ file: 'application-postgres.yml', password: state.password });
        addExposed(state.password);
      }
      state.lastYmlMode = ymlEl.value;
      state.lastYmlPassword = state.password;

      // .env
      if (state.envPendingRemoval) {
        files.push('D .env');
        notes.push('<span class="accent">.env deja de rastrearse,</span> pero sigue visible en los commits anteriores.');
        state.envTracked = false;
        state.envPendingRemoval = false;
        state.lastEnvPassword = null;
      } else if (!state.envTracked && !ignoreEnv) {
        files.push('+ .env');
        state.envTracked = true;
        state.lastEnvPassword = state.password;
        leaks.push({ file: '.env', password: state.password });
        addExposed(state.password);
      } else if (state.envTracked && state.lastEnvPassword !== state.password) {
        files.push('M .env');
        state.lastEnvPassword = state.password;
        leaks.push({ file: '.env', password: state.password });
        addExposed(state.password);
        if (ignoreEnv) notes.push('<span class="peach">.gitignore no lo detuvo:</span> .env ya estaba rastreado. Falta git rm --cached .env.');
      }

      if (!ignoreBuild) {
        files.push('+ build/ (archivos generados)');
        notes.push('<span class="peach">build/ no debería subirse:</span> son archivos generados y pesados.');
      }

      if (!files.length) {
        appendLog(['<span class="log-req">$ git add . &amp;&amp; git commit -m "Commit #' + num + '"</span>',
          '<span class="log-dim">nothing to commit, working tree clean</span>']);
        setFeedback('<span>No hay cambios que subir. Prueba cambiar el YAML, el .gitignore o la contraseña.</span>', null);
        return;
      }

      const h = hash();
      state.commits.push({ num: num, hash: h, files: files, leaks: leaks, notes: notes });
      appendLog([
        '<span class="log-req">$ git add . &amp;&amp; git commit -m "Commit #' + num + '"</span>',
        '<span class="log-dim">[main ' + h + '] ' + files.length + ' file(s) changed</span>',
        files.map(function (f) { return '<span class="' + (f.indexOf('.env') !== -1 && f.indexOf('.env.example') === -1 && f.charAt(0) !== 'D' ? 'log-err' : 'log-dim') + '">  ' + escapeHtml(f) + '</span>'; }).join('\n'),
        '<span class="log-req">$ git push</span>',
        '<span class="log-dim">To github.com:tu-usuario/jardin-db.git</span>',
        leaks.length ? '<span class="log-err">   ' + h + '  main -&gt; main   (con secretos)</span>' : '<span class="log-ok">   ' + h + '  main -&gt; main</span>'
      ]);
      renderHistory();
      evaluate();
    }

    function evaluate() {
      const activeExposed = state.exposed.filter(function (pw) { return state.revoked.indexOf(pw) === -1; });
      const hardcoded = ymlEl.value === 'hardcoded';
      if (activeExposed.length) {
        const steps = [];
        steps.push('<strong>cambiar la contraseña</strong>');
        if (state.envTracked && !state.envPendingRemoval) steps.push('<strong>git rm --cached .env</strong> y marcar .env en el .gitignore');
        else if (!ignoreEnvEl.checked) steps.push('marcar .env en el .gitignore');
        if (hardcoded) steps.push('volver a <code>${DB_PASSWORD}</code> en el YAML');
        const numbered = steps.map(function (txt, i) { return (i + 1) + ') ' + txt; });
        setFeedback('<span><strong class="primary">La contraseña que usas HOY está en el historial público.</strong> Borrar el archivo no basta. Haz en orden: ' + numbered.join(' · ') + '.</span>', 'warn');
      } else if (state.exposed.length) {
        const pending = (state.envTracked && !state.envPendingRemoval) || hardcoded || !ignoreEnvEl.checked;
        if (pending) {
          setFeedback('<span><strong class="peach">Bien: la clave filtrada ya no sirve.</strong> Pero si haces push así, la NUEVA también se filtrará: ' +
            (state.envTracked ? 'saca .env con <code>git rm --cached .env</code>' : (hardcoded ? 'vuelve a <code>${DB_PASSWORD}</code>' : 'marca .env en el .gitignore')) + '.</span>', 'warn');
        } else {
          setFeedback('<span><strong class="accent">Situación controlada.</strong> Las claves viejas siguen en el historial, pero ya no abren nada, y la actual vive solo en tu .env. Para borrarlas también del historial: git filter-repo.</span>', 'ok');
        }
      } else if (state.commits.length) {
        setFeedback('<span><strong class="accent">Repositorio limpio.</strong> A GitHub llegó el código, .env.example y el YAML con ${DB_PASSWORD}. Tu contraseña sigue solo en tu equipo.</span>', 'ok');
      }
    }

    function rmCached() {
      if (!state.envTracked) {
        appendLog(['<span class="log-req">$ git rm --cached .env</span>', '<span class="log-err">fatal: pathspec \'.env\' did not match any files</span>', '<span class="log-dim">// .env no está rastreado: no hay nada que sacar</span>']);
        return;
      }
      state.envPendingRemoval = true;
      appendLog(['<span class="log-req">$ git rm --cached .env</span>', '<span class="log-dim">rm \'.env\'   // se saca de Git, el archivo sigue en tu disco</span>']);
      if (!ignoreEnvEl.checked) {
        appendLog(['<span class="log-warn">// ¡Ojo! .env no está en el .gitignore: el próximo git add . lo vuelve a agregar</span>']);
      }
    }

    function rotate() {
      state.revoked.push(state.password);
      state.rotations += 1;
      state.password = 'Nueva-Clave-' + (2027 + state.rotations);
      appendLog([
        '<span class="log-req">$ docker exec -it jardin-postgres psql -U jardin -d jardin</span>',
        '<span class="log-dim">jardin=# ALTER USER jardin WITH PASSWORD \'•••••\';</span>',
        '<span class="log-ok">ALTER ROLE   // .env actualizado con la clave nueva</span>'
      ]);
      renderHistory();
      evaluate();
    }

    function reset() {
      state = initialState();
      ignoreEnvEl.checked = false;
      ignoreBuildEl.checked = true;
      ymlEl.value = 'placeholder';
      logEl.innerHTML = '<span class="log-dim">// Proyecto jardin-db listo para el primer push.\n// .env existe en tu disco con DB_PASSWORD=Clase-Jardin-2027</span>';
      setFeedback('<span>Configura el <code>.gitignore</code> y el YAML, y pulsa <strong>&nbsp;push</strong>. Empieza con el error típico: <code>.env</code> sin ignorar.</span>', null);
      renderHistory();
    }

    // Botón extra para sacar .env del repositorio (git rm --cached)
    const rmBtn = document.createElement('button');
    rmBtn.type = 'button';
    rmBtn.className = 'lab-btn lab-btn--ghost';
    rmBtn.textContent = 'git rm --cached .env';
    rotateBtn.parentNode.insertBefore(rmBtn, rotateBtn);

    pushBtn.addEventListener('click', push);
    rmBtn.addEventListener('click', rmCached);
    rotateBtn.addEventListener('click', rotate);
    resetBtn.addEventListener('click', reset);
    reset();
  })();

  // ===== 6. Laboratorio 3: la abeja recorre el jardín por páginas =====
  // Simula GET /api/flores/pagina con las 8 flores de application.yml:
  // mismo ORDER BY, OFFSET, límite max-page-size = 50 y error 400 por campo inexistente.
  (function pageLab() {
    const root = document.getElementById('page-lab');
    if (!root) return;
    const colorEl = document.getElementById('page-color');
    const sortEl = document.getElementById('page-sort');
    const dirEl = document.getElementById('page-dir');
    const sizeEl = document.getElementById('page-size');
    const tieEl = document.getElementById('page-tiebreak');
    const prevBtn = document.getElementById('page-prev');
    const nextBtn = document.getElementById('page-next');
    const logEl = document.getElementById('page-log');
    const listEl = document.getElementById('page-list');
    const metaEl = document.getElementById('page-meta');
    const feedbackEl = document.getElementById('page-feedback');

    const FLORES = [
      { id: 1, nombre: 'Girasol', color: 'amarillo', nectarMl: 30 },
      { id: 2, nombre: 'Lavanda', color: 'morado', nectarMl: 8 },
      { id: 3, nombre: 'Rosa', color: 'rojo', nectarMl: 20 },
      { id: 4, nombre: 'Orquídea', color: 'blanco', nectarMl: 12 },
      { id: 5, nombre: 'Tulipán', color: 'naranja', nectarMl: 15 },
      { id: 6, nombre: 'Diente de león', color: 'amarillo', nectarMl: 6 },
      { id: 7, nombre: 'Jazmín', color: 'blanco', nectarMl: 18 },
      { id: 8, nombre: 'Hortensia', color: 'azul', nectarMl: 25 }
    ];
    const COLUMNAS = { id: 'id', nombre: 'nombre', color: 'color', nectarMl: 'nectar_ml' };
    const MAX_PAGE_SIZE = 50;
    let page = 0;

    function compare(a, b, field) {
      const x = a[field];
      const y = b[field];
      if (typeof x === 'number') return x - y;
      return String(x).localeCompare(String(y), 'es');
    }

    function hasTies(rows, field) {
      const seen = {};
      return rows.some(function (f) {
        const k = String(f[field]);
        if (seen[k]) return true;
        seen[k] = true;
        return false;
      });
    }

    function setFeedback(html, kind) {
      feedbackEl.innerHTML = '<span>' + html + '</span>';
      feedbackEl.classList.toggle('lab-feedback--warn', kind === 'warn');
      feedbackEl.classList.toggle('lab-feedback--success', kind === 'ok');
    }

    function render() {
      const color = colorEl.value;
      const field = sortEl.value;
      const dir = dirEl.value;
      const requested = Number(sizeEl.value);
      const size = Math.min(requested, MAX_PAGE_SIZE);
      const tie = tieEl.checked && field !== 'id';
      const query = function (p) {
        return '/api/flores/pagina?' + (color ? 'color=' + color + '&' : '') +
          'page=' + p + '&size=' + requested + '&sort=' + field + (dir === 'desc' ? ',desc' : '') + (tie ? '&sort=id' : '');
      };

      if (!COLUMNAS[field]) {
        logEl.innerHTML = '<span class="log-req">GET ' + escapeHtml(query(page)) + '</span>\n\n' +
          '<span class="log-err">HTTP 400 · application/problem+json</span>\n' +
          escapeHtml('{\n  "title": "Orden inválido",\n  "status": 400,\n  "detail": "No se puede ordenar por \'precio\'.\n             Usa: id, nombre, color o nectarMl",\n  "codigo": "ORDEN_INVALIDO"\n}');
        listEl.innerHTML = '<div class="garden-empty">Sin datos: la petición se rechazó antes de consultar la base de datos.</div>';
        metaEl.textContent = '';
        setFeedback('<strong class="primary">400 · Orden inválido.</strong> Flor no tiene el atributo <code>precio</code>: Spring Data lanza <code>PropertyReferenceException</code> y <code>ManejadorErrores</code> la convierte en un ProblemDetail (Módulo 8).', 'warn');
        prevBtn.disabled = true;
        nextBtn.disabled = true;
        return;
      }

      let rows = FLORES.filter(function (f) { return !color || f.color === color; });
      const ties = hasTies(rows, field);
      // Con &sort=id el orden es estable; sin desempate, los empates salen en cualquier orden
      rows = rows.map(function (f) { return { f: f, r: Math.random() }; })
        .sort(function (a, b) {
          const main = compare(a.f, b.f, field) * (dir === 'desc' ? -1 : 1);
          if (main !== 0) return main;
          return (tie || field === 'id') ? a.f.id - b.f.id : a.r - b.r;
        })
        .map(function (x) { return x.f; });

      const total = rows.length;
      const totalPages = Math.max(1, Math.ceil(total / size));
      if (page > totalPages - 1) page = totalPages - 1;
      const offset = page * size;
      const content = rows.slice(offset, offset + size);
      const last = page >= totalPages - 1;
      const orderSql = 'f.' + COLUMNAS[field] + (dir === 'desc' ? ' desc' : '') + (tie ? ', f.id' : '');

      logEl.innerHTML = [
        '<span class="log-req">GET ' + escapeHtml(query(page)) + '</span>',
        '',
        '<span class="log-dim">-- 1) la página</span>',
        'select f.id, f.color, f.nectar_ml, f.nombre',
        'from flores f' + (color ? '\nwhere upper(f.color) = upper(\'' + color + '\')' : ''),
        'order by ' + orderSql,
        'offset <span class="log-ok">' + offset + '</span> rows fetch first <span class="log-ok">' + size + '</span> rows only',
        '',
        '<span class="log-dim">-- 2) el total</span>',
        'select count(f.id) from flores f' + (color ? ' where ...' : '') + '   <span class="log-ok">→ ' + total + '</span>'
      ].join('\n');

      listEl.innerHTML = content.map(function (f) {
        const pct = Math.round(f.nectarMl / 30 * 100);
        return '<div class="flower-card"><span class="flower-card__id">#' + f.id + '</span>' +
          '<span><span class="flower-card__name">' + escapeHtml(f.nombre) + '</span> <span class="flower-card__color">' + escapeHtml(f.color) + '</span>' +
          '<span class="nectar-track"><span class="nectar-fill" style="width:' + pct + '%"></span></span></span>' +
          '<span class="flower-card__ml">' + f.nectarMl + ' ml</span></div>';
      }).join('');
      metaEl.innerHTML = '<span>página <strong class="accent">' + page + '</strong> de 0–' + (totalPages - 1) + '</span><span>·</span><span>total <strong class="peach">' + total + '</strong></span>';

      if (requested > MAX_PAGE_SIZE) {
        setFeedback('<strong class="peach">Pediste size=' + requested + ', pero el servidor entrega máximo ' + MAX_PAGE_SIZE + '</strong> (spring.data.web.pageable.max-page-size). Así se protege la base de datos de descargas gigantes.', 'warn');
      } else if (ties && !tie && field !== 'id') {
        setFeedback('<strong class="peach">Sin desempate:</strong> hay flores con el mismo ' + field + '. Cambia de página varias veces: el orden entre ellas puede variar y una flor podría repetirse en dos páginas. Activa <code>&amp;sort=id</code>.', 'warn');
      } else {
        setFeedback('<strong class="accent">Página ' + page + '</strong> (empiezan en 0): se saltaron ' + offset + ' flores (page × size) y se trajeron hasta ' + size + '. ' + (last ? 'Es la última página (ultima: true).' : 'Hay más: pulsa Siguiente.'), 'ok');
      }
      prevBtn.disabled = page === 0;
      nextBtn.disabled = last;
    }

    [colorEl, sortEl, dirEl, sizeEl, tieEl].forEach(function (el) {
      el.addEventListener('change', function () { page = 0; render(); });
    });
    prevBtn.addEventListener('click', function () { if (page > 0) { page -= 1; render(); } });
    nextBtn.addEventListener('click', function () { page += 1; render(); });
    render();
  })();

  // ===== 7. Laboratorio 4: sigue las claves foráneas =====
  // Las 4 tablas reales de jardin-db con los datos sembrados desde application.yml.
  (function fkLab() {
    const grid = document.getElementById('fk-grid');
    if (!grid) return;
    const sqlEl = document.getElementById('fk-sql');
    const jsonEl = document.getElementById('fk-json');
    const jsonTitle = document.getElementById('fk-json-title');

    const JARDINES = [
      { id: 1, nombre: 'Jardín Botánico', ubicacion: 'Medellín' },
      { id: 2, nombre: 'Huerta Escolar', ubicacion: 'Envigado' }
    ];
    const FLORES = [
      { id: 1, nombre: 'Girasol', color: 'amarillo', nectarMl: 30, jardinId: 1 },
      { id: 2, nombre: 'Lavanda', color: 'morado', nectarMl: 8, jardinId: 1 },
      { id: 3, nombre: 'Rosa', color: 'rojo', nectarMl: 20, jardinId: 1 },
      { id: 4, nombre: 'Orquídea', color: 'blanco', nectarMl: 12, jardinId: 1 },
      { id: 5, nombre: 'Tulipán', color: 'naranja', nectarMl: 15, jardinId: 1 },
      { id: 6, nombre: 'Diente de león', color: 'amarillo', nectarMl: 6, jardinId: 2 },
      { id: 7, nombre: 'Jazmín', color: 'blanco', nectarMl: 18, jardinId: 2 },
      { id: 8, nombre: 'Hortensia', color: 'azul', nectarMl: 25, jardinId: 2 }
    ];
    const ABEJAS = [
      { id: 1, nombre: 'Melisa', colmena: 'Norte' },
      { id: 2, nombre: 'Zumbo', colmena: 'Norte' },
      { id: 3, nombre: 'Polen', colmena: 'Sur' }
    ];
    const FAVORITAS = [[1, 1], [1, 2], [1, 7], [2, 1], [2, 3], [3, 8]]; // [abeja_id, flor_id]

    function table(title, head, rows, kind, extraClass) {
      let html = '<div class="fk-table' + (extraClass || '') + '"><span class="fk-table__title">' + title + '</span>' +
        '<div class="fk-row fk-row--head">' + head.map(function (h) { return '<span>' + h + '</span>'; }).join('') + '</div>';
      rows.forEach(function (r) {
        const tag = kind ? 'button type="button" data-kind="' + kind + '" data-id="' + r.key + '"' : 'div data-key="' + r.key + '"';
        const close = kind ? 'button' : 'div';
        html += '<' + tag + ' class="fk-row" data-row="' + title + ':' + r.key + '">' +
          r.cells.map(function (c) { return '<span>' + escapeHtml(String(c)) + '</span>'; }).join('') + '</' + close + '>';
      });
      return html + '</div>';
    }

    grid.innerHTML =
      table('jardines', ['id', 'nombre'], JARDINES.map(function (j) { return { key: j.id, cells: [j.id, j.nombre] }; }), 'jardin') +
      table('flores', ['id', 'nombre', 'jardin_id'], FLORES.map(function (f) { return { key: f.id, cells: [f.id, f.nombre, f.jardinId] }; }), 'flor') +
      table('abeja_flor_favorita', ['abeja_id', 'flor_id'], FAVORITAS.map(function (p) { return { key: p[0] + '-' + p[1], cells: [p[0], p[1]] }; }), null, ' fk-table--join') +
      table('abejas', ['id', 'nombre'], ABEJAS.map(function (a) { return { key: a.id, cells: [a.id, a.nombre] }; }), 'abeja');

    function mark(selected, related) {
      grid.querySelectorAll('.fk-row').forEach(function (el) {
        const key = el.dataset.row;
        el.classList.toggle('is-sel', selected.indexOf(key) !== -1);
        el.classList.toggle('is-rel', related.indexOf(key) !== -1);
      });
    }

    function resumen(f) {
      return { id: f.id, nombre: f.nombre, color: f.color, nectarMl: f.nectarMl };
    }

    function pretty(obj) {
      return escapeHtml(JSON.stringify(obj, null, 1).replace(/\n\s*/g, ' ').replace(/\[ /g, '[\n  ').replace(/\}, \{/g, '},\n  {'));
    }

    function show(kind, id) {
      let sql;
      let json;
      let title;
      if (kind === 'jardin') {
        const j = JARDINES.find(function (x) { return x.id === id; });
        const flores = FLORES.filter(function (f) { return f.jardinId === id; });
        mark(['jardines:' + id], flores.map(function (f) { return 'flores:' + f.id; }));
        sql = '<span class="log-dim">-- @OneToMany(mappedBy = "jardin") + @EntityGraph</span>\nselect j.*, f.*\nfrom jardines j\nleft join flores f <span class="log-ok">on f.jardin_id = j.id</span>\nwhere j.id = ' + id + '\norder by f.id';
        title = 'GET /api/jardines/' + id;
        json = pretty({ id: j.id, nombre: j.nombre, ubicacion: j.ubicacion, cantidadFlores: flores.length, flores: flores.map(resumen) });
      } else if (kind === 'flor') {
        const f = FLORES.find(function (x) { return x.id === id; });
        const j = JARDINES.find(function (x) { return x.id === f.jardinId; });
        const pares = FAVORITAS.filter(function (p) { return p[1] === id; });
        mark(['flores:' + id], ['jardines:' + j.id].concat(pares.map(function (p) { return 'abeja_flor_favorita:' + p[0] + '-' + p[1]; }), pares.map(function (p) { return 'abejas:' + p[0]; })));
        sql = '<span class="log-dim">-- @ManyToOne: la FK está en la misma fila</span>\nselect f.*, j.* from flores f\njoin jardines j <span class="log-ok">on j.id = f.jardin_id</span>  -- ' + f.jardinId + '\nwhere f.id = ' + id + '\n\n<span class="log-dim">-- lado inverso del @ManyToMany</span>\nselect a.* from abejas a\njoin abeja_flor_favorita af <span class="log-ok">on af.abeja_id = a.id</span>\nwhere af.flor_id = ' + id;
        title = 'GET /api/flores/' + id + '  +  /abejas';
        json = pretty({ id: f.id, nombre: f.nombre, color: f.color, nectarMl: f.nectarMl, jardinId: j.id, jardinNombre: j.nombre }) +
          '\n\n' + pretty(pares.map(function (p) { const a = ABEJAS.find(function (x) { return x.id === p[0]; }); return { id: a.id, nombre: a.nombre, colmena: a.colmena }; }));
      } else {
        const a = ABEJAS.find(function (x) { return x.id === id; });
        const pares = FAVORITAS.filter(function (p) { return p[0] === id; });
        mark(['abejas:' + id], pares.map(function (p) { return 'abeja_flor_favorita:' + p[0] + '-' + p[1]; }).concat(pares.map(function (p) { return 'flores:' + p[1]; })));
        sql = '<span class="log-dim">-- @ManyToMany @JoinTable + @EntityGraph</span>\nselect a.*, f.*\nfrom abejas a\nleft join abeja_flor_favorita af <span class="log-ok">on af.abeja_id = a.id</span>\nleft join flores f <span class="log-ok">on f.id = af.flor_id</span>\nwhere a.id = ' + id + '\norder by f.id';
        title = 'GET /api/abejas/' + id;
        json = pretty({ id: a.id, nombre: a.nombre, colmena: a.colmena,
          floresFavoritas: pares.map(function (p) { return resumen(FLORES.find(function (f) { return f.id === p[1]; })); }) });
      }
      sqlEl.innerHTML = sql;
      jsonTitle.textContent = title;
      jsonEl.innerHTML = json;
    }

    grid.addEventListener('click', function (e) {
      const btn = e.target.closest('button[data-kind]');
      if (!btn) return;
      show(btn.dataset.kind, Number(btn.dataset.id));
    });
    show('jardin', 2);
  })();
})();
