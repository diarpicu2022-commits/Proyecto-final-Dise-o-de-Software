package com.riego.inteligente.exception;

/** Bloque 13: Se lanza cuando una válvula tiene falla mecánica o no existe. */
public class ValvulaBloqueadaException extends RuntimeException {
    public ValvulaBloqueadaException(String mensaje) {
        super(mensaje);
    }
}