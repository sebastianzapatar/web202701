package com.curso.jardin.ejemplos;

import com.curso.jardin.dto.FlorRequest;
import com.curso.jardin.dto.FlorResponse;
import com.curso.jardin.modelo.Flor;

import java.util.ArrayList;
import java.util.List;

/**
 * EJEMPLO DIDÁCTICO: el mismo FlorMapper, pero escrito A MANO (sin MapStruct).
 *
 * Es exactamente lo que MapStruct genera en FlorMapperImpl. Escribirlo a mano está bien
 * para 2 o 3 DTOs; con 20 entidades son cientos de líneas repetitivas, y si agregas un
 * campo al DTO y olvidas copiarlo aquí, el error es SILENCIOSO (llega null).
 * MapStruct, con unmappedTargetPolicy = ERROR, se niega a COMPILAR en ese caso.
 */
public class FlorMapperManual {

    public FlorResponse aResponse(Flor flor) {
        if (flor == null) {
            return null;
        }
        // "Aplanar" el jardín: hay que cuidar el null a mano
        Long jardinId = flor.getJardin() == null ? null : flor.getJardin().getId();
        String jardinNombre = flor.getJardin() == null ? null : flor.getJardin().getNombre();
        return new FlorResponse(flor.getId(), flor.getNombre(), flor.getColor(), flor.getNectarMl(),
                jardinId, jardinNombre);
    }

    public List<FlorResponse> aResponse(List<Flor> flores) {
        List<FlorResponse> resultado = new ArrayList<>(flores.size());
        for (Flor flor : flores) {
            resultado.add(aResponse(flor));
        }
        return resultado;
        // o, con Streams (Cap. 11): return flores.stream().map(this::aResponse).toList();
    }

    public Flor aEntidad(FlorRequest request) {
        return new Flor(request.nombre(), request.color(), request.nectarMl()); // sin id ni jardín
    }

    public void actualizar(FlorRequest request, Flor flor) {
        flor.setNombre(request.nombre());
        flor.setColor(request.color());
        flor.setNectarMl(request.nectarMl());
    }
}
