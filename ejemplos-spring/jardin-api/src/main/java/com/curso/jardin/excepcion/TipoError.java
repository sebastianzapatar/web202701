package com.curso.jardin.excepcion;

/**
 * QUÉ CLASE de error ocurrió, dicho en el idioma del NEGOCIO (no de HTTP).
 *
 * Las excepciones del jardín dicen "es un NO_ENCONTRADO" o "es un CONFLICTO";
 * el ManejadorErrores decide a qué código HTTP corresponde cada tipo (404, 409, 400).
 * Así el servicio sigue sin saber nada de HTTP.
 */
public enum TipoError {
    NO_ENCONTRADO,        // el recurso pedido no existe              → 404
    CONFLICTO,            // choca con el estado actual / una regla   → 409
    SOLICITUD_INVALIDA    // los datos tienen sentido técnico, no de negocio → 400
}
