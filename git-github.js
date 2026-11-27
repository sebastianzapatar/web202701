(function () {
  'use strict';

  const CHAPTERS = [
    { h: 0, num: '00', title: 'Portada', sub: 'Git y GitHub · Fundamentos y Buenas Prácticas' },
    { h: 1, num: 'QZ', title: 'Quiz Diagnóstico', sub: '6 preguntas antes de empezar (Autoevaluación / Proyector)' },
    { h: 2, num: '01', title: '¿Por qué Control de Versiones?', sub: 'El caos sin versionado, conceptos clave y arquitectura distribuida' },
    { h: 3, num: '02', title: 'Git vs. GitHub', sub: 'Diferencia fundamental, tabla comparativa y 6 mitos desmentidos' },
    { h: 4, num: '03', title: 'Primeros Pasos y 3 Áreas', sub: 'Configuración, .git/, Working·Staging·Repo, stash y Simulador Lab' },
    { h: 5, num: '04', title: 'Commits Claros y .gitignore', sub: 'Commits atómicos, Conventional Commits y qué nunca subir' },
    { h: 6, num: '05', title: 'Ramas, Fusiones y Conflictos', sub: 'Branches, switch, Fast-Forward vs. 3-Way, conflictos, rebase y cherry-pick' },
    { h: 7, num: '06', title: 'GitHub y Trabajo en Equipo', sub: 'clone/fetch/pull/push, SSH/PAT/gh, Pull Requests y GitHub Flow' },
    { h: 8, num: '07', title: 'Red de Seguridad y Mantenimiento', sub: 'restore/revert/reset, git reflog, README, SemVer/Releases y Actions' },
    { h: 9, num: '08', title: 'GitLab y Bitbucket', sub: 'Otras plataformas sobre Git, Merge Request vs. PR y cuándo elegirlas' },
    { h: 10, num: 'FIN', title: 'Chuleta y Cierre', sub: '12 comandos esenciales, mini-reto de aula y serie del curso' }
  ];

  // ===== 1. Reveal.js (misma configuración responsive que index.html y spring-boot.html) =====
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

  // ===== 2. HUD e índice modal =====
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
      if (ch.num === '00' || ch.num === 'FIN' || ch.num === 'QZ') {
        hudChapterEl.textContent = ch.title;
      } else {
        hudChapterEl.textContent = 'Mód. ' + parseInt(ch.num, 10) + ' · ' + ch.title;
      }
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

  // ===== 4. Quiz Diagnóstico Inicial =====
  const QUESTIONS = [
    {
      topic: 'TEMA 1 · LOCAL VS. INTERNET',
      moduleRef: 'Módulo 2',
      text: 'Si desconectas tu computador de internet, ¿puedes seguir haciendo git commit en tu proyecto?',
      options: [
        { key: 'A', label: 'Sí, porque Git funciona de forma local en tu máquina.' },
        { key: 'B', label: 'No, porque cada commit necesita conectarse a GitHub.' },
        { key: 'C', label: 'Solo si tienes cuenta paga de GitHub Pro.' },
        { key: 'D', label: 'Aún no lo sé / Nunca he usado Git.', unsure: true }
      ],
      correct: 0,
      explain: 'Git es distribuido y trabaja 100% en tu PC. Solo necesitas internet cuando sincronizas con GitHub mediante push o pull.'
    },
    {
      topic: 'TEMA 2 · GIT VS. GITHUB',
      moduleRef: 'Módulo 2',
      text: '¿Cuál frase describe con mayor precisión la diferencia entre Git y GitHub?',
      options: [
        { key: 'A', label: 'Son lo mismo; GitHub es simplemente el nombre actual de Git.' },
        { key: 'B', label: 'Git es el programa de control de versiones; GitHub es una plataforma en la nube que aloja repositorios Git.' },
        { key: 'C', label: 'GitHub se instala en tu PC y Git es la página web.' },
        { key: 'D', label: 'Todavía confundo ambos términos.', unsure: true }
      ],
      correct: 1,
      explain: 'Git es el motor local que registra versiones; GitHub es el servicio web que aloja esos repositorios y suma colaboración.'
    },
    {
      topic: 'TEMA 3 · ¿QUÉ ES UN COMMIT?',
      moduleRef: 'Módulo 3–4',
      text: 'En un repositorio Git, ¿qué significa crear un commit?',
      options: [
        { key: 'A', label: 'Escribir un comentario // TODO dentro del archivo Java.' },
        { key: 'B', label: 'Subir automáticamente tu carpeta completa a internet.' },
        { key: 'C', label: 'Guardar una instantánea de tus cambios con autor, fecha y mensaje en tu historial local.' },
        { key: 'D', label: 'Aún no tengo claro qué es un commit.', unsure: true }
      ],
      correct: 2,
      explain: 'Un commit registra una fotografía fiel del estado preparado (Staging) dentro de tu repositorio local (.git/).'
    },
    {
      topic: 'TEMA 4 · RAMAS (BRANCHES)',
      moduleRef: 'Módulo 5',
      text: 'Vas a programar un nuevo módulo de pagos sin arriesgar la versión estable que ya funciona. ¿Qué haces en Git?',
      options: [
        { key: 'A', label: 'Duplicas la carpeta como proyecto_pagos_final2.' },
        { key: 'B', label: 'Creas una rama (branch) aparte para trabajar aislado y luego fusionarla.' },
        { key: 'C', label: 'Borras el historial anterior para empezar limpio.' },
        { key: 'D', label: 'No sé cómo se manejan las ramas todavía.', unsure: true }
      ],
      correct: 1,
      explain: 'Las ramas son punteros ligeros que te dejan desarrollar en paralelo manteniendo main siempre estable y funcional.'
    },
    {
      topic: 'TEMA 5 · PULL REQUESTS',
      moduleRef: 'Módulo 6',
      text: 'En GitHub, ¿para qué sirve principalmente una Pull Request (PR)?',
      options: [
        { key: 'A', label: 'Para descargar un repositorio de internet por primera vez.' },
        { key: 'B', label: 'Para ignorar archivos temporales como .env o target/.' },
        { key: 'C', label: 'Para proponer integrar tu rama en otra y que el equipo revise y comente el código.' },
        { key: 'D', label: 'Nunca había escuchado qué es una Pull Request.', unsure: true }
      ],
      correct: 2,
      explain: 'Una Pull Request abre un espacio de revisión técnica (Code Review) antes de fusionar cambios hacia main.'
    },
    {
      topic: 'TEMA 6 · ECOSISTEMA (GITLAB / BITBUCKET)',
      moduleRef: 'Módulo 8',
      text: 'Si mañana trabajas en una empresa que usa GitLab o Bitbucket en vez de GitHub, ¿debes aprender otro sistema de versiones?',
      options: [
        { key: 'A', label: 'Sí, cada plataforma tiene comandos totalmente distintos.' },
        { key: 'B', label: 'No, todas funcionan sobre Git: add, commit, branch, merge y push siguen siendo iguales.' },
        { key: 'C', label: 'Solo sirve GitHub si programas en Java o Spring Boot.' },
        { key: 'D', label: 'No conozco GitLab ni Bitbucket todavía.', unsure: true }
      ],
      correct: 1,
      explain: 'Git es el estándar universal debajo de GitHub, GitLab y Bitbucket. Si dominas Git, puedes trabajar en las tres.'
    }
  ];

  const quizStage = document.getElementById('quiz-stage');
  const stepLabelEl = document.getElementById('quiz-step-label');
  const dotsEl = document.getElementById('quiz-dots');
  const modeBtn = document.getElementById('quiz-mode-btn');
  const resetQuizBtn = document.getElementById('quiz-reset-btn');

  if (quizStage && stepLabelEl && dotsEl) {
    let currentIdx = 0;
    let showingSummary = false;
    let projectorMode = false;
    let answers = QUESTIONS.map(function () { return null; });
    let revealed = QUESTIONS.map(function () { return false; });

    function countCorrect() {
      let c = 0;
      QUESTIONS.forEach(function (q, i) {
        if (revealed[i] && answers[i] === q.correct) c += 1;
      });
      return c;
    }

    function renderDots() {
      dotsEl.innerHTML = '';
      QUESTIONS.forEach(function (q, i) {
        const dot = document.createElement('button');
        dot.type = 'button';
        dot.className = 'quiz-dot';
        dot.setAttribute('aria-label', 'Ir a pregunta ' + (i + 1));
        if (!showingSummary && i === currentIdx) dot.classList.add('is-current');
        if (revealed[i] && answers[i] !== null) {
          if (answers[i] === q.correct) dot.classList.add('is-correct');
          else if (q.options[answers[i]].unsure) dot.classList.add('is-unsure');
          else dot.classList.add('is-wrong');
        }
        dot.addEventListener('click', function () {
          showingSummary = false;
          currentIdx = i;
          renderQuiz();
        });
        dotsEl.appendChild(dot);
      });
    }

    function renderSummary() {
      // Asegurar que las respuestas marcadas cuenten al llegar al resumen
      QUESTIONS.forEach(function (q, i) {
        if (answers[i] !== null) revealed[i] = true;
      });
      const score = countCorrect();
      const answeredCount = answers.filter(function (a) { return a !== null; }).length;

      let level = 'Nivel Inicial · Explorador';
      let note = 'Excelente punto de partida: vamos desde cero paso a paso para que Git y GitHub te queden clarísimos hoy.';
      if (score >= 5) {
        level = 'Nivel Sólido · Listo para Colaborar';
        note = 'Ya tienes muy buena base conceptual. Aprovecha especialmente los módulos de buenas prácticas, conflictos, reflog y GitLab/Bitbucket.';
      } else if (score >= 3) {
        level = 'Nivel Intermedio · En Camino';
        note = 'Conoces varios términos clave. Hoy vamos a conectar las piezas para dominar el flujo local, ramas y Pull Requests sin dudas.';
      }

      stepLabelEl.textContent = 'Diagnóstico Final (' + answeredCount + '/6 respondidas)';
      renderDots();

      let breakdownHtml = '';
      QUESTIONS.forEach(function (q, i) {
        const a = answers[i];
        let tagText = 'Sin responder';
        let tagClass = 'peach';
        if (a !== null) {
          if (a === q.correct) { tagText = 'Correcta'; tagClass = 'accent'; }
          else if (q.options[a].unsure) { tagText = 'Por descubrir'; tagClass = 'peach'; }
          else { tagText = 'Repasar · ' + q.moduleRef; tagClass = 'primary'; }
        }
        breakdownHtml +=
          '<div class="quiz-breakdown__item">' +
            '<span>' + escapeHtml((i + 1) + '. ' + q.topic.replace(/^TEMA \d+ · /, '')) + '</span>' +
            '<span class="quiz-breakdown__tag ' + tagClass + '">' + escapeHtml(tagText) + '</span>' +
          '</div>';
      });

      quizStage.innerHTML =
        '<div class="quiz-summary">' +
          '<div class="quiz-score-box">' +
            '<span class="quiz-score-num">' + score + ' / ' + QUESTIONS.length + '</span>' +
            '<span class="quiz-level-pill">' + escapeHtml(level) + '</span>' +
            '<p class="quiz-score-note">' + escapeHtml(note) + '</p>' +
          '</div>' +
          '<div class="quiz-breakdown">' + breakdownHtml + '</div>' +
        '</div>' +
        '<div class="quiz-footer">' +
          '<button type="button" class="lab-btn lab-btn--ghost" id="quiz-back-q">← Revisar preguntas</button>' +
          '<button type="button" class="lab-btn lab-btn--primary" id="quiz-go-mod1">Empezar Módulo 1 →</button>' +
        '</div>';

      const backBtn = document.getElementById('quiz-back-q');
      const goMod1Btn = document.getElementById('quiz-go-mod1');
      if (backBtn) {
        backBtn.addEventListener('click', function () {
          showingSummary = false;
          currentIdx = 0;
          renderQuiz();
        });
      }
      if (goMod1Btn) {
        goMod1Btn.addEventListener('click', function () {
          jumpToSlide(2, 0);
        });
      }
    }

    function renderQuiz() {
      if (showingSummary) {
        renderSummary();
        return;
      }

      const q = QUESTIONS[currentIdx];
      const selected = answers[currentIdx];
      const isRev = revealed[currentIdx];

      stepLabelEl.textContent = 'Pregunta ' + (currentIdx + 1) + ' de ' + QUESTIONS.length;
      renderDots();

      let optionsHtml = '';
      q.options.forEach(function (opt, idx) {
        let cls = 'quiz-option';
        if (isRev) {
          if (idx === q.correct) cls += ' is-correct';
          else if (idx === selected && opt.unsure) cls += ' is-unsure';
          else if (idx === selected) cls += ' is-wrong';
        } else if (idx === selected) {
          cls += ' is-selected';
        }
        optionsHtml +=
          '<button type="button" class="' + cls + '" data-opt-idx="' + idx + '">' +
            '<span class="quiz-option__key">' + opt.key + '</span>' +
            '<span>' + escapeHtml(opt.label) + '</span>' +
          '</button>';
      });

      let expClass = 'quiz-explanation';
      let expText = projectorMode
        ? 'Modo Proyector activo: escucha a tus estudiantes, marca una opción (opcional) y pulsa "Revelar respuesta".'
        : 'Elige una opción para ver la explicación inmediata. No hay penalización por responder "Aún no lo sé".';

      if (isRev) {
        if (selected === q.correct) {
          expClass += ' is-correct';
          expText = '¡Correcto! ' + q.explain;
        } else if (selected !== null && q.options[selected].unsure) {
          expClass += ' is-unsure';
          expText = '¡Perfecto reconocerlo! Justo lo aprenderemos claro en el ' + q.moduleRef + ': ' + q.explain;
        } else if (selected !== null) {
          expClass += ' is-wrong';
          expText = 'Buena oportunidad para aclararlo (' + q.moduleRef + '): ' + q.explain;
        } else {
          expClass += ' is-correct';
          expText = 'Respuesta correcta (' + q.options[q.correct].key + '): ' + q.explain;
        }
      }

      const isLast = currentIdx === QUESTIONS.length - 1;

      quizStage.innerHTML =
        '<div class="quiz-question-meta">' +
          '<span>' + escapeHtml(q.topic) + '</span>' +
          '<span>Aciertos: ' + countCorrect() + ' / ' + QUESTIONS.length + '</span>' +
        '</div>' +
        '<p class="quiz-question-text">' + escapeHtml(q.text) + '</p>' +
        '<div class="quiz-options">' + optionsHtml + '</div>' +
        '<div class="' + expClass + '">' + escapeHtml(expText) + '</div>' +
        '<div class="quiz-footer">' +
          '<div class="toolbar-group">' +
            '<button type="button" class="lab-btn lab-btn--ghost" id="quiz-prev-btn"' + (currentIdx === 0 ? ' disabled' : '') + '>← Anterior</button>' +
            (projectorMode && !isRev ? '<button type="button" class="lab-btn lab-btn--warm" id="quiz-reveal-btn">Revelar respuesta</button>' : '') +
          '</div>' +
          '<div class="toolbar-group">' +
            '<button type="button" class="lab-btn lab-btn--primary" id="quiz-next-btn">' + (isLast ? 'Ver diagnóstico →' : 'Siguiente →') + '</button>' +
          '</div>' +
        '</div>';

      quizStage.querySelectorAll('[data-opt-idx]').forEach(function (btn) {
        btn.addEventListener('click', function () {
          const idx = Number(btn.dataset.optIdx);
          answers[currentIdx] = idx;
          if (!projectorMode) revealed[currentIdx] = true;
          renderQuiz();
        });
      });

      const prevBtn = document.getElementById('quiz-prev-btn');
      const revealBtn = document.getElementById('quiz-reveal-btn');
      const nextBtn = document.getElementById('quiz-next-btn');

      if (prevBtn) {
        prevBtn.addEventListener('click', function () {
          if (currentIdx > 0) { currentIdx -= 1; renderQuiz(); }
        });
      }
      if (revealBtn) {
        revealBtn.addEventListener('click', function () {
          revealed[currentIdx] = true;
          renderQuiz();
        });
      }
      if (nextBtn) {
        nextBtn.addEventListener('click', function () {
          if (currentIdx < QUESTIONS.length - 1) {
            currentIdx += 1;
          } else {
            showingSummary = true;
          }
          renderQuiz();
        });
      }
    }

    if (modeBtn) {
      modeBtn.addEventListener('click', function () {
        projectorMode = !projectorMode;
        modeBtn.setAttribute('aria-pressed', String(projectorMode));
        modeBtn.textContent = projectorMode ? 'Modo: Proyector (Clase)' : 'Modo: Autoevaluación';
        modeBtn.className = projectorMode ? 'lab-btn lab-btn--warm' : 'lab-btn lab-btn--ghost';
        renderQuiz();
      });
    }

    if (resetQuizBtn) {
      resetQuizBtn.addEventListener('click', function () {
        currentIdx = 0;
        showingSummary = false;
        answers = QUESTIONS.map(function () { return null; });
        revealed = QUESTIONS.map(function () { return false; });
        renderQuiz();
      });
    }

    renderQuiz();
  }

  // ===== 5. Laboratorio Visual: Simulador de Las 3 Áreas de Git + GitHub =====
  const editBtn = document.getElementById('gl-edit');
  const addBtn = document.getElementById('gl-add');
  const commitBtn = document.getElementById('gl-commit');
  const branchBtn = document.getElementById('gl-branch');
  const pushBtn = document.getElementById('gl-push');
  const resetLabBtn = document.getElementById('gl-reset');
  const msgInput = document.getElementById('gl-msg');
  const feedbackEl = document.getElementById('gl-feedback');
  const workListEl = document.getElementById('gl-work-list');
  const stageListEl = document.getElementById('gl-stage-list');
  const localListEl = document.getElementById('gl-local-list');
  const remoteListEl = document.getElementById('gl-remote-list');
  const workCountEl = document.getElementById('gl-work-count');
  const stageCountEl = document.getElementById('gl-stage-count');
  const branchBadgeEl = document.getElementById('gl-branch-badge');
  const remoteCountEl = document.getElementById('gl-remote-count');
  const termEl = document.getElementById('gl-term');

  if (editBtn && addBtn && commitBtn && pushBtn && workListEl && stageListEl && localListEl && remoteListEl) {
    const HASH_POOL = ['a3f91c2', 'b71d80f', 'c92e44a', 'd40a61b', 'e88f19c', 'f13b72d', '7a6c29e', '5e0d84f'];
    const SAMPLE_FILES = ['App.java', 'Usuario.java', 'README.md', 'Validacion.java'];
    const SAMPLE_MSGS = [
      'feat: validar usuario',
      'fix: evitar correo vacío',
      'docs: actualizar README',
      'refactor: limpiar servicio'
    ];

    let state;

    function initLab() {
      state = {
        branch: 'main',
        hasFeatBranch: false,
        editSeq: 0,
        hashSeq: 0,
        working: [],
        staging: [],
        localCommits: [
          { hash: '10f4a01', branch: 'main', msg: 'chore: proyecto inicial' }
        ],
        remoteCommits: [
          { hash: '10f4a01', branch: 'main', msg: 'chore: proyecto inicial' }
        ],
        logs: [
          { cmd: '$ git status', out: 'On branch main — nothing to commit, working tree clean.', type: 'ok' }
        ]
      };
      if (msgInput) msgInput.value = SAMPLE_MSGS[0];
      setFeedback('Estado inicial limpio. Pulsa "1. Editar App.java" para modificar un archivo en tu Working Directory.', '');
      renderLab();
    }

    function setFeedback(text, kind) {
      if (!feedbackEl) return;
      feedbackEl.textContent = text;
      feedbackEl.className = 'lab-feedback' + (kind ? ' lab-feedback--' + kind : '');
    }

    function pushLog(cmd, out, type) {
      state.logs.push({ cmd: cmd, out: out, type: type || 'ok' });
      if (state.logs.length > 6) state.logs.shift();
    }

    function renderLab() {
      // 1. Working Dir
      if (state.working.length === 0) {
        workListEl.innerHTML = '<div class="git-zone__empty">Limpio (sin cambios pendientes)</div>';
      } else {
        workListEl.innerHTML = state.working.map(function (f) {
          return '<div class="git-item git-item--modified">' +
            '<div class="git-item__top"><strong>' + escapeHtml(f.name) + '</strong><span class="primary">M</span></div>' +
            '<span class="git-item__msg">' + escapeHtml(f.change) + '</span>' +
          '</div>';
        }).join('');
      }
      workCountEl.textContent = String(state.working.length);

      // 2. Staging Area
      if (state.staging.length === 0) {
        stageListEl.innerHTML = '<div class="git-zone__empty">Vacío (usa git add)</div>';
      } else {
        stageListEl.innerHTML = state.staging.map(function (f) {
          return '<div class="git-item git-item--staged">' +
            '<div class="git-item__top"><strong>' + escapeHtml(f.name) + '</strong><span class="peach">A</span></div>' +
            '<span class="git-item__msg">Listo para commit</span>' +
          '</div>';
        }).join('');
      }
      stageCountEl.textContent = String(state.staging.length);

      // 3. Local Repo
      branchBadgeEl.textContent = 'HEAD→' + state.branch;
      localListEl.innerHTML = state.localCommits.slice().reverse().map(function (c, idx) {
        const bCls = c.branch === 'main' ? 'git-item__branch' : 'git-item__branch git-item__branch--feat';
        return '<div class="git-item git-item--commit">' +
          '<div class="git-item__top">' +
            '<span class="git-item__hash">' + escapeHtml(c.hash) + '</span>' +
            '<span class="' + bCls + '">' + escapeHtml(c.branch) + (idx === 0 ? ' *' : '') + '</span>' +
          '</div>' +
          '<span class="git-item__msg">' + escapeHtml(c.msg) + '</span>' +
        '</div>';
      }).join('');

      // 4. Remote GitHub
      remoteCountEl.textContent = String(state.remoteCommits.length);
      remoteListEl.innerHTML = state.remoteCommits.slice().reverse().map(function (c) {
        const bCls = c.branch === 'main' ? 'git-item__branch' : 'git-item__branch git-item__branch--feat';
        return '<div class="git-item git-item--remote">' +
          '<div class="git-item__top">' +
            '<span class="git-item__hash">' + escapeHtml(c.hash) + '</span>' +
            '<span class="' + bCls + '">origin/' + escapeHtml(c.branch) + '</span>' +
          '</div>' +
          '<span class="git-item__msg">' + escapeHtml(c.msg) + '</span>' +
        '</div>';
      }).join('');

      // Botón rama dinámico
      if (branchBtn) {
        if (!state.hasFeatBranch) {
          branchBtn.textContent = 'git switch -c feat';
        } else {
          branchBtn.textContent = state.branch === 'main' ? 'git switch feat' : 'git switch main';
        }
      }

      // Terminal
      if (termEl) {
        termEl.innerHTML = state.logs.map(function (entry) {
          const cls = entry.type === 'err' ? 't-err' : (entry.type === 'warn' ? 't-warn' : 't-ok');
          return '<span class="t-cmd">' + escapeHtml(entry.cmd) + '</span>\n<span class="' + cls + '">' + escapeHtml(entry.out) + '</span>';
        }).join('\n');
        termEl.scrollTop = termEl.scrollHeight;
      }
    }

    editBtn.addEventListener('click', function () {
      const file = SAMPLE_FILES[state.editSeq % SAMPLE_FILES.length];
      state.editSeq += 1;
      const existing = state.working.find(function (f) { return f.name === file; });
      if (!existing) {
        state.working.push({ name: file, change: '+ líneas editadas (#' + state.editSeq + ')' });
      } else {
        existing.change = '+ nueva edición (#' + state.editSeq + ')';
      }
      pushLog('$ # Editando ' + file + ' en el editor', 'modified: ' + file + ' (solo en Working Directory)', 'warn');
      setFeedback('Editaste ' + file + '. Git detecta el cambio en Working Directory, pero todavía NO está preparado. Pulsa "2. git add".', 'warn');
      renderLab();
    });

    addBtn.addEventListener('click', function () {
      if (state.working.length === 0) {
        pushLog('$ git add .', 'Nada nuevo que preparar. Edita primero un archivo.', 'err');
        setFeedback('No hay cambios en Working Directory. Pulsa primero "1. Editar App.java".', 'warn');
        renderLab();
        return;
      }
      const names = state.working.map(function (f) { return f.name; }).join(' ');
      state.working.forEach(function (f) {
        if (!state.staging.some(function (s) { return s.name === f.name; })) {
          state.staging.push({ name: f.name });
        }
      });
      state.working = [];
      pushLog('$ git add ' + names, 'Changes to be committed: ' + names + ' (en Staging Area)', 'ok');
      setFeedback('¡Listo! Los cambios pasaron al Staging Area (Index). Ahora escribe un mensaje claro y pulsa "3. git commit".', 'success');
      renderLab();
    });

    commitBtn.addEventListener('click', function () {
      if (state.staging.length === 0) {
        pushLog('$ git commit -m "..."', 'nothing to commit — usa git add primero para preparar cambios.', 'err');
        setFeedback('El Staging Area está vacío. Debes pasar tus cambios con "2. git add" antes de confirmar.', 'warn');
        renderLab();
        return;
      }
      const msg = (msgInput && msgInput.value.trim()) || 'feat: actualizar código';
      const hash = HASH_POOL[state.hashSeq % HASH_POOL.length];
      state.hashSeq += 1;
      state.localCommits.push({ hash: hash, branch: state.branch, msg: msg });
      state.staging = [];
      if (msgInput) msgInput.value = SAMPLE_MSGS[state.hashSeq % SAMPLE_MSGS.length];

      pushLog('$ git commit -m "' + msg + '"', '[' + state.branch + ' ' + hash + '] ' + msg + ' (SOLO en tu PC)', 'ok');
      setFeedback('Commit ' + hash + ' guardado en tu REPO LOCAL (' + state.branch + '). Fíjate que GitHub aún NO lo tiene: pulsa "4. git push".', 'success');
      renderLab();
    });

    if (branchBtn) {
      branchBtn.addEventListener('click', function () {
        if (!state.hasFeatBranch) {
          state.hasFeatBranch = true;
          state.branch = 'feat';
          pushLog('$ git switch -c feat', 'Switched to a new branch \'feat\'', 'ok');
          setFeedback('Creaste y cambiaste a la rama "feat". Los próximos commits vivirán en esta rama sin tocar "main".', 'success');
        } else if (state.branch === 'main') {
          state.branch = 'feat';
          pushLog('$ git switch feat', 'Switched to branch \'feat\'', 'ok');
          setFeedback('Ahora HEAD apunta a la rama "feat".', 'success');
        } else {
          state.branch = 'main';
          pushLog('$ git switch main', 'Switched to branch \'main\'', 'ok');
          setFeedback('Volviste a la rama principal "main".', 'success');
        }
        renderLab();
      });
    }

    pushBtn.addEventListener('click', function () {
      const pending = state.localCommits.filter(function (lc) {
        return !state.remoteCommits.some(function (rc) { return rc.hash === lc.hash; });
      });
      if (pending.length === 0) {
        pushLog('$ git push origin ' + state.branch, 'Everything up-to-date (GitHub ya está sincronizado).', 'warn');
        setFeedback('GitHub ya tiene todos tus commits locales. Haz un nuevo cambio y commit para volver a sincronizar.', 'warn');
        renderLab();
        return;
      }
      pending.forEach(function (c) { state.remoteCommits.push(c); });
      pushLog('$ git push origin ' + state.branch, 'To github.com:curso/proyecto.git — ' + pending.length + ' commit(s) enviados a GitHub.', 'ok');
      setFeedback('¡Sincronizado! Ahora GitHub (origin) tiene tus ' + pending.length + ' commit(s) nuevos y tu equipo puede verlos o revisar una PR.', 'success');
      renderLab();
    });

    if (resetLabBtn) {
      resetLabBtn.addEventListener('click', initLab);
    }

    initLab();
  }
})();
