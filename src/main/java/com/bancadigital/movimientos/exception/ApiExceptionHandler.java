package com.bancadigital.movimientos.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

/**
 * Manejador global de excepciones para la API REST.
 *
 * Cualquier excepción que se capture aquí se transforma
 * en una respuesta JSON controlada.
 */
@RestControllerAdvice
public class ApiExceptionHandler {

    /**
     * Maneja el caso en el que la cuenta no existe para el IBAN dado.
     *
     * Devuelve:
     *   - HTTP 404 Not Found
     *   - Body: { "mensaje": "Cuenta no encontrada" }
     */
    @ExceptionHandler(CuentaNoEncontradaException.class)
    public ResponseEntity<Map<String, String>> handleCuentaNoEncontrada(CuentaNoEncontradaException ex) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of("mensaje", "Cuenta no encontrada"));
    }
}
