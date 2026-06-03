package com.riego.inteligente.exception;

/** Bloque 13: Se lanza cuando un sensor no tiene conexión o no existe en el sistema. */
public class SensorSinConexionException extends RuntimeException {
    public SensorSinConexionException(String mensaje) {
        super(mensaje);
    }
}