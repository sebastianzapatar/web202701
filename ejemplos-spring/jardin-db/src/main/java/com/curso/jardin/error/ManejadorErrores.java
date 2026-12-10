package com.curso.jardin.error;

import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.core.PropertyReferenceException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * MANEJADOR CENTRAL DE ERRORES: el ÚNICO lugar donde una excepción se convierte en respuesta HTTP.
 *
 * @RestControllerAdvice = @ControllerAdvice + @ResponseBody:
 *   "vigila" a TODOS los @RestController; si un método lanza una excepción,
 *   Spring busca aquí un @ExceptionHandler para ese tipo y devuelve lo que ese método retorne, en JSON.
 *
 * ProblemDetail (estándar RFC 9457): TODOS los errores tienen la misma forma
 * y el Content-Type application/problem+json:
 *   {"title":"Flor no encontrada","status":404,"detail":"No existe una flor con id 99",
 *    "codigo":"FLOR_NO_ENCONTRADA"}
 *
 * extends ResponseEntityExceptionHandler (HERENCIA, Cap. 9): la superclase de Spring ya traduce a
 * ProblemDetail los errores propios de Spring MVC (JSON mal formado, tipo de parámetro incorrecto,
 * método no permitido 405, ruta inexistente 404...). Nosotros SOBRESCRIBIMOS (@Override) solo lo que
 * queremos personalizar: polimorfismo en acción.
 *
 * ORDEN: si varias @ExceptionHandler sirven, Spring elige la del tipo MÁS ESPECÍFICO.
 *   FlorNoEncontradaException → errorDelJardin(...) (atiende a la superclase JardinException)
 *                               aunque Exception también "sirva".
 *   Exception.class (la más general) es la red de seguridad: solo atrapa lo que nadie más atrapó.
 */
@Slf4j
@RestControllerAdvice
public class ManejadorErrores extends ResponseEntityExceptionHandler {

    // ========== 1. NUESTRAS excepciones: UN solo método para toda la familia JardinException ==========

    /**
     * Atiende FlorNoEncontrada, JardinNoEncontrado, AbejaNoEncontrada, NectarInsuficiente,
     * NombreDuplicado... y cualquier excepción nueva que herede de JardinException.
     */
    @ExceptionHandler(JardinException.class)
    public ProblemDetail errorDelJardin(JardinException ex) {
        // switch moderno (Cap. 5): de TIPO de negocio a código HTTP
        HttpStatus estado = switch (ex.getTipo()) {
            case NO_ENCONTRADO -> HttpStatus.NOT_FOUND;            // 404
            case CONFLICTO -> HttpStatus.CONFLICT;                  // 409
            case SOLICITUD_INVALIDA -> HttpStatus.BAD_REQUEST;      // 400
        };
        log.warn("{} ({}): {}", ex.getTitulo(), estado.value(), ex.getMessage());
        return problema(estado, ex.getTitulo(), ex.getMessage(), ex.getCodigo());
    }

    // ========== 2. Errores de la BASE DE DATOS ==========

    /** La BASE DE DATOS rechazó la operación (UNIQUE, NOT NULL, clave foránea...). */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ProblemDetail integridadDeDatos(DataIntegrityViolationException ex) {
        // El mensaje original trae SQL, nombres de tablas y restricciones: se registra, NO se envía.
        log.warn("La base de datos rechazó la operación: {}", ex.getMostSpecificCause().getMessage());
        return problema(HttpStatus.CONFLICT, "Conflicto con los datos guardados",
                "La operación viola una restricción de la base de datos (por ejemplo, un nombre repetido)",
                "CONFLICTO_DE_DATOS");
    }

    // ========== 3. Errores de la PETICIÓN que detecta Spring ==========

    /** ?sort=precio → la entidad Flor no tiene "precio". */
    @ExceptionHandler(PropertyReferenceException.class)
    public ProblemDetail ordenInvalido(PropertyReferenceException ex) {
        return problema(HttpStatus.BAD_REQUEST, "Orden inválido",
                "No se puede ordenar por '" + ex.getPropertyName() + "'. Usa: id, nombre, color o nectarMl",
                "ORDEN_INVALIDO");
    }

    /** @Valid falló: devolvemos un mapa campo → mensaje (en vez del JSON gigante por defecto). */
    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        Map<String, String> errores = new LinkedHashMap<>();
        for (FieldError campo : ex.getBindingResult().getFieldErrors()) {
            errores.putIfAbsent(campo.getField(), campo.getDefaultMessage());
        }
        ProblemDetail problema = problema(HttpStatus.BAD_REQUEST, "Datos inválidos",
                "La petición tiene " + errores.size() + " campo(s) con errores", "DATOS_INVALIDOS");
        problema.setProperty("errores", errores); // propiedad extra: {"errores":{"nombre":"..."}}
        return handleExceptionInternal(ex, problema, headers, status, request);
    }

    /** JSON mal escrito: falta una llave, una coma, comillas... */
    @Override
    protected ResponseEntity<Object> handleHttpMessageNotReadable(
            HttpMessageNotReadableException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        ProblemDetail problema = problema(HttpStatus.BAD_REQUEST, "JSON mal formado",
                "Revisa la sintaxis del cuerpo: llaves, comillas y comas", "JSON_MAL_FORMADO");
        return handleExceptionInternal(ex, problema, headers, status, request);
    }

    /** /api/flores/abc → "abc" no se puede convertir a Long. */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ProblemDetail tipoIncorrecto(MethodArgumentTypeMismatchException ex) {
        return problema(HttpStatus.BAD_REQUEST, "Parámetro inválido",
                "El valor '" + ex.getValue() + "' no es válido para '" + ex.getName() + "'", "PARAMETRO_INVALIDO");
    }

    // ========== 4. RED DE SEGURIDAD: cualquier error inesperado → 500 ==========

    /** NUNCA se envía la traza ni el mensaje interno al cliente. */
    @ExceptionHandler(Exception.class)
    public ProblemDetail inesperado(Exception ex) {
        log.error("Error inesperado", ex); // la traza completa queda en el log del servidor
        return problema(HttpStatus.INTERNAL_SERVER_ERROR, "Error interno",
                "Ocurrió un error inesperado. Inténtalo de nuevo más tarde", "ERROR_INTERNO");
    }

    /** Arma el ProblemDetail con el mismo formato para TODOS los errores. */
    private static ProblemDetail problema(HttpStatus estado, String titulo, String detalle, String codigo) {
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(estado, detalle);
        problema.setTitle(titulo);
        problema.setProperty("codigo", codigo);
        return problema;
    }
}
