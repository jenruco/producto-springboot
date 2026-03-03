package com.jenruco.productos.exception;

import org.hibernate.exception.ConstraintViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /**
     * Maneja errores de validación en los argumentos de los métodos del controlador.
     * Recorre los errores de campo y los agrupa en un mapa para retornar una respuesta detallada.
     *
     * @param ex {@link MethodArgumentNotValidException} excepción lanzada cuando un argumento anotado con @Valid falla la validación
     * @return {@link ResponseEntity} con {@link ErrorResponse} que contiene el detalle de los campos inválidos y estado HTTP 400
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 03-03-2026
     * 
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex) {
        log.warn("Error de argumentos", ex);
        Map<String, String> errors = new HashMap<>();
        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            errors.put(error.getField(), error.getDefaultMessage());
        }
        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.BAD_REQUEST.value(), errors.toString(), LocalDateTime.now());
        return ResponseEntity.badRequest().body(errorResponse);
    }

    /**
     * Maneja errores de integridad de datos, como registros duplicados o violaciones de restricciones de la base de datos.
     *
     * @param ex {@link DataIntegrityViolationException} excepción lanzada cuando se viola una restricción de integridad de datos
     * @return {@link ResponseEntity} con {@link ErrorResponse} con mensaje genérico y estado HTTP 400
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 03-03-2026
     * 
     */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponse> handleDataIntegrity(DataIntegrityViolationException ex) {
        log.warn("Datos inválidos o duplicados: ", ex);
        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.BAD_REQUEST.value(), "Datos inválidos o duplicados, comuníquese con área de soporte", LocalDateTime.now());
        return ResponseEntity.badRequest().body(errorResponse);
    }

    /**
     * Maneja errores de violación de restricciones a nivel de Hibernate,
     * como claves foráneas o restricciones únicas definidas en el esquema.
     *
     * @param ex {@link ConstraintViolationException} excepción lanzada por Hibernate al violar una restricción de integridad
     * @return {@link ResponseEntity} con {@link ErrorResponse} con mensaje genérico y estado HTTP 400
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 03-03-2026
     * 
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorResponse> handleDataConstraint(ConstraintViolationException ex) {
        log.warn("Error de violación de integridad", ex);
        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.BAD_REQUEST.value(), "Error de violación de integridad, comuníquese con área de soporte", LocalDateTime.now());
        return ResponseEntity.badRequest().body(errorResponse);
    }

    /**
     * Maneja cualquier excepción no controlada por los demás handlers.
     * Actúa como red de seguridad para errores inesperados del sistema.
     *
     * @param ex {@link Exception} excepción genérica no capturada por otros manejadores
     * @return {@link ResponseEntity} con {@link ErrorResponse} con mensaje genérico y estado HTTP 500
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 03-03-2026
     * 
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleAll(Exception ex) {
        log.error("Error interno", ex);
        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error interno, comuníquese con área de soporte", LocalDateTime.now());
        return ResponseEntity.internalServerError().body(errorResponse);
    }
}
