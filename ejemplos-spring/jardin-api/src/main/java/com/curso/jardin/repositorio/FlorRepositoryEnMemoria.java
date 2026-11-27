package com.curso.jardin.repositorio;

import com.curso.jardin.config.JardinProperties;
import com.curso.jardin.modelo.Flor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Implementación EN MEMORIA del repositorio (sin base de datos).
 *
 * @Repository le dice a Spring: "crea UN objeto de esta clase al arrancar y
 * entrégaselo a quien necesite un FlorRepository" (Inyección de Dependencias).
 *
 * ¡Ojo! Los datos viven en la RAM: al detener la aplicación se pierden.
 * Es perfecto para aprender; más adelante lo cambiaremos por una base de datos.
 */
@Repository
public class FlorRepositoryEnMemoria implements FlorRepository {

    // ConcurrentHashMap: como un HashMap, pero seguro cuando varias abejas
    // (peticiones HTTP) llegan al mismo tiempo; Tomcat atiende cada una en su propio hilo.
    private final Map<Long, Flor> flores = new ConcurrentHashMap<>();

    // Generador de ids 1, 2, 3... también seguro entre hilos.
    private final AtomicLong secuencia = new AtomicLong();

    /**
     * Constructor: sembramos el jardín con las flores de application.yml (jardin.flores-iniciales).
     * Spring INYECTA el JardinProperties que creó a partir del YAML.
     * Así, cambiar las flores iniciales es editar configuración, no código Java.
     */
    public FlorRepositoryEnMemoria(JardinProperties propiedades) {
        propiedades.floresIniciales().forEach(f ->
                guardar(new Flor(null, f.nombre(), f.color(), f.nectarMl())));
    }

    @Override
    public List<Flor> buscarTodas() {
        // Copiamos a una lista nueva y ordenamos por id para que la respuesta sea predecible.
        List<Flor> resultado = new ArrayList<>(flores.values());
        resultado.sort(Comparator.comparing(Flor::id));
        return resultado;
    }

    @Override
    public Optional<Flor> buscarPorId(Long id) {
        // Optional.ofNullable: si get(id) devuelve null → Optional.empty()
        return Optional.ofNullable(flores.get(id));
    }

    @Override
    public Flor guardar(Flor flor) {
        // Flor nueva (sin id) → le asignamos el siguiente número de la secuencia.
        Flor aGuardar = (flor.id() == null) ? flor.conId(secuencia.incrementAndGet()) : flor;
        flores.put(aGuardar.id(), aGuardar);
        return aGuardar;
    }

    @Override
    public boolean eliminar(Long id) {
        // remove devuelve el valor anterior, o null si no existía.
        return flores.remove(id) != null;
    }
}
