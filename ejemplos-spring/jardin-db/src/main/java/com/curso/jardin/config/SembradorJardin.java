package com.curso.jardin.config;

import com.curso.jardin.modelo.Abeja;
import com.curso.jardin.modelo.Flor;
import com.curso.jardin.modelo.Jardin;
import com.curso.jardin.repositorio.AbejaRepository;
import com.curso.jardin.repositorio.JardinRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

/**
 * Siembra jardines, flores y abejas de application.yml (bloque "siembra:")
 * SOLO si la base de datos está vacía.
 *
 *   - Con H2 en memoria la BD nace vacía en cada arranque → siempre siembra.
 *   - Con PostgreSQL los datos PERSISTEN → siembra solo la primera vez.
 *
 * Muestra las tres relaciones en acción:
 *   jardin.plantar(flor)          → @OneToMany / @ManyToOne  (cascade PERSIST guarda las flores)
 *   abeja.agregarFavorita(flor)   → @ManyToMany              (filas en abeja_flor_favorita)
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class SembradorJardin implements CommandLineRunner {

    private final JardinRepository jardines;
    private final AbejaRepository abejas;
    private final SiembraProperties siembra;

    @Override
    @Transactional
    public void run(String... args) {
        long existentes = jardines.count();
        if (existentes > 0) {
            log.info("La base de datos ya tiene {} jardines: no se siembra nada", existentes);
            return;
        }

        Map<String, Flor> floresPorNombre = new HashMap<>();
        int totalFlores = 0;
        for (SiembraProperties.JardinInicial j : siembra.jardines()) {
            Jardin jardin = new Jardin(j.nombre(), j.ubicacion());
            for (SiembraProperties.FlorInicial f : j.flores()) {
                Flor flor = new Flor(f.nombre(), f.color(), f.nectarMl());
                jardin.plantar(flor);                 // mantiene los DOS lados sincronizados
                floresPorNombre.put(flor.getNombre(), flor);
                totalFlores++;
            }
            jardines.save(jardin);                    // cascade PERSIST: INSERT del jardín y de sus flores
        }

        for (SiembraProperties.AbejaInicial a : siembra.abejas()) {
            Abeja abeja = new Abeja(a.nombre(), a.colmena());
            a.floresFavoritas().forEach(nombre -> abeja.agregarFavorita(floresPorNombre.get(nombre)));
            abejas.save(abeja);                       // INSERT en abejas + filas en abeja_flor_favorita
        }

        log.info("Jardín sembrado: {} jardines, {} flores y {} abejas desde application.yml",
                siembra.jardines().size(), totalFlores, siembra.abejas().size());
    }
}
