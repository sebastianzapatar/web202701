package com.curso.jardin.ejemplos;

import com.curso.jardin.dto.FlorRequest;
import com.curso.jardin.modelo.Flor;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Ejemplos ejecutables de la presentación (Módulo 5: Records y Lombok).
 * Ejecútalos en IntelliJ con el ▶ verde junto a cada método, o con: ./gradlew test
 */
class RecordYLombokTest {

    // ======================= RECORD =======================

    @Test
    void unRecordGeneraAccesoresEqualsYToString() {
        FlorRequest a = new FlorRequest("Rosa", "rojo", 20);
        FlorRequest b = new FlorRequest("Rosa", "rojo", 20);

        assertEquals("Rosa", a.nombre());              // accesor: nombre(), no getNombre()
        assertEquals(a, b);                            // equals compara los DATOS, no la referencia
        assertEquals(a.hashCode(), b.hashCode());      // hashCode coherente con equals
        assertEquals("FlorRequest[nombre=Rosa, color=rojo, nectarMl=20]", a.toString());
    }

    @Test
    void laClaseClasicaHaceLoMismoPeroConMuchoMasCodigo() {
        FlorRequestClasica a = new FlorRequestClasica("Rosa", "rojo", 20);
        FlorRequestClasica b = new FlorRequestClasica("Rosa", "rojo", 20);

        assertEquals(a, b);                            // funciona... porque lo escribimos a mano
        assertEquals("FlorRequestClasica[nombre=Rosa, color=rojo, nectarMl=20]", a.toString());
    }

    @Test
    void unRecordEsInmutableParaCambiarSeCreaOtro() {
        Flor girasol = new Flor(1L, "Girasol", "amarillo", 30);
        Flor visitado = girasol.conNectar(25);         // NO hay setNectarMl(...)

        assertEquals(30, girasol.nectarMl());          // el original no cambió
        assertEquals(25, visitado.nectarMl());         // es un objeto nuevo
    }

    @Test
    void losRecordsFuncionanEnColeccionesGraciasAEqualsYHashCode() {
        Set<FlorRequest> pedidos = new HashSet<>();
        pedidos.add(new FlorRequest("Rosa", "rojo", 20));
        pedidos.add(new FlorRequest("Rosa", "rojo", 20)); // duplicado: no se agrega

        assertEquals(1, pedidos.size());
    }

    // ======================= LOMBOK =======================

    @Test
    void lombokDataGeneraGettersSettersYToString() {
        Abeja abeja = new Abeja();                     // @NoArgsConstructor
        abeja.setNombre("A-17");                       // setter generado por @Data
        abeja.setColmena("Norte");
        abeja.recoger(5);

        assertEquals("A-17", abeja.getNombre());       // getter generado por @Data
        assertEquals(5, abeja.getNectarCargadoMl());
        assertEquals("Abeja(nombre=A-17, colmena=Norte, nectarCargadoMl=5)", abeja.toString());
    }

    @Test
    void lombokBuilderCreaObjetosLegibles() {
        Abeja abeja = Abeja.builder()                  // @Builder
                .nombre("B-02")
                .colmena("Sur")
                .nectarCargadoMl(3)
                .build();

        assertEquals("Sur", abeja.getColmena());
        assertEquals(new Abeja("B-02", "Sur", 3), abeja); // @AllArgsConstructor + equals de @Data
    }

    @Test
    void conDataElEqualsCambiaSiElObjetoCambia() {
        Abeja a = new Abeja("C-09", "Norte", 0);
        Abeja b = new Abeja("C-09", "Norte", 0);
        assertEquals(a, b);

        b.recoger(4);                                  // b es mutable: su estado cambió
        assertNotEquals(a, b);
        assertTrue(b.getNectarCargadoMl() > a.getNectarCargadoMl());
    }
}
