package com.curso.jardin.error;

/**
 * Regla de negocio: no puede haber dos flores con el mismo nombre → 409 (tipo CONFLICTO).
 * El servicio la lanza ANTES de llegar a la base de datos. Si aun así se cuela un duplicado,
 * la restricción UNIQUE de la tabla lo detiene (DataIntegrityViolationException, también 409).
 */
public class NombreDuplicadoException extends JardinException {

    public NombreDuplicadoException(String nombre) {
        super(TipoError.CONFLICTO, "Nombre repetido", "NOMBRE_DUPLICADO",
                "Ya existe una flor llamada " + nombre);
    }
}
