package com.curso.jardin.excepcion;

import lombok.extern.slf4j.Slf4j;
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
 * @RestControllerAdvice = @ControllerAdvice + @ResponseBody: vigila a TODOS los @RestController.
 * Si un método lanza una excepción, Spring busca aquí el @ExceptionHandler de ese tipo.
 *
 * Todas las respuestas de error tienen la MISMA forma (ProblemDetail, RFC 9457):
 *   {"title":"Flor no encontrada","status":404,
 *    "detail":"No existe una flor con id 99","codigo":"FLOR_NO_ENCONTRADA"}
 *
 * extends ResponseEntityExceptionHandler: la superclase de Spring ya convierte en ProblemDetail
 * los errores propios de Spring MVC (método no permitido 405, ruta inexistente...).
 * Sobrescribimos (@Override) los que queremos personalizar.
 *
 * ORDEN: gana el @ExceptionHandler del tipo MÁS ESPECÍFICO.
 *   FlorNoEncontradaException → errorDelJardin (atiende a su superclase JardinException)
 *   Exception                  → inesperado (la red de seguridad, solo si nadie más la atendió)
 */
@Slf4j
@RestControllerAdvice
public class ManejadorErrores extends ResponseEntityExceptionHandler {

    // ========== 1. NUESTRAS excepciones: UN solo método para toda la familia ==========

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

    // ========== 2. Errores de la PETICIÓN que detecta Spring ==========

    /** @Valid falló: un mensaje por campo en "errores" (en vez del JSON gigante por defecto). */
    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        Map<String, String> errores = new LinkedHashMap<>();
        for (FieldError campo : ex.getBindingResult().getFieldErrors()) {
            errores.putIfAbsent(campo.getField(), campo.getDefaultMessage());
        }
        ProblemDetail problema = problema(HttpStatus.BAD_REQUEST, "Datos inválidos",
                "La petición tiene " + errores.size() + " campo(s) con errores", "DATOS_INVALIDOS");
        problema.setProperty("errores", errores);
        return handleExceptionInternal(ex, problema, headers, status, request);
    }

    /** JSON mal escrito (falta una llave, una coma...). */
    @Override
    protected ResponseEntity<Object> handleHttpMessageNotReadable(
            HttpMessageNotReadableException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        ProblemDetail problema = problema(HttpStatus.BAD_REQUEST, "JSON mal formado",
                "Revisa la sintaxis del cuerpo: llaves, comillas y comas", "JSON_MAL_FORMADO");
        return handleExceptionInternal(ex, problema, headers, status, request);
    }

    /** /api/flores/abc → "abc" no es un número. */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ProblemDetail tipoIncorrecto(MethodArgumentTypeMismatchException ex) {
        return problema(HttpStatus.BAD_REQUEST, "Parámetro inválido",
                "El valor '" + ex.getValue() + "' no es válido para '" + ex.getName() + "'", "PARAMETRO_INVALIDO");
    }

    // ========== 3. RED DE SEGURIDAD: cualquier error inesperado → 500 ==========

    @ExceptionHandler(Exception.class)
    public ProblemDetail inesperado(Exception ex) {
        log.error("Error inesperado", ex);  // la traza completa queda SOLO en el log del servidor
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
