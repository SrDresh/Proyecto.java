package com.javatech.exception;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice
public class ManejoExcepciones {
    @ExceptionHandler(ProductoNoEncontradoException.class)
    public ResponseEntity<ErrorApi> manejarProductoNoEncontrado(
            ProductoNoEncontradoException exception, HttpServletRequest request) {
        return crearRespuesta(HttpStatus.NOT_FOUND, exception.getMessage(), request, Map.of());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorApi> manejarValidacionDeCampos(
            MethodArgumentNotValidException exception, HttpServletRequest request) {
        Map<String, String> detalles = new LinkedHashMap<>();
        for (FieldError fieldError : exception.getBindingResult().getFieldErrors()) {
            detalles.putIfAbsent(fieldError.getField(), fieldError.getDefaultMessage());
        }
        return crearRespuesta(HttpStatus.BAD_REQUEST, "Hay campos inválidos.", request, detalles);
    }

    @ExceptionHandler({
        ConstraintViolationException.class,
        HandlerMethodValidationException.class,
        MethodArgumentTypeMismatchException.class
    })
    public ResponseEntity<ErrorApi> manejarParametroInvalido(
            Exception exception, HttpServletRequest request) {
        return crearRespuesta(HttpStatus.BAD_REQUEST, exception.getMessage(), request, Map.of());
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorApi> manejarCuerpoInvalido(
            HttpMessageNotReadableException exception, HttpServletRequest request) {
        return crearRespuesta(
                HttpStatus.BAD_REQUEST,
                "El cuerpo JSON no es válido o tiene un formato incorrecto.",
                request,
                Map.of());
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorApi> manejarIntegridadDeDatos(
            DataIntegrityViolationException exception, HttpServletRequest request) {
        return crearRespuesta(
                HttpStatus.BAD_REQUEST,
                "Los datos enviados incumplen una restricción de la base de datos.",
                request,
                Map.of());
    }

    private ResponseEntity<ErrorApi> crearRespuesta(
            HttpStatus estado, String mensaje, HttpServletRequest request, Map<String, String> detalles) {
        ErrorApi error = new ErrorApi(
                Instant.now(),
                estado.value(),
                estado.getReasonPhrase(),
                mensaje,
                request.getRequestURI(),
                detalles);
        return ResponseEntity.status(estado).body(error);
    }
}
