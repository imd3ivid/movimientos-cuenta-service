package com.bancadigital.movimientos.exception;

/**
 * Excepción de runtime que lanzaremos cuando
 * una cuenta no exista para un IBAN dado.
 *
 * La manejaremos en un @RestControllerAdvice para devolver 404.
 */
public class CuentaNoEncontradaException extends RuntimeException {

    public CuentaNoEncontradaException(String iban) {
        super("Cuenta no encontrada para IBAN: " + iban);
    }
}