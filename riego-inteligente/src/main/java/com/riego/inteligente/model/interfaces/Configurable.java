package com.riego.inteligente.model.interfaces;

/**
 * Interfaz que define el contrato de configuración para dispositivos IoT.
 * Bloque 10: Interfaces — todos sus miembros son public y abstract implícitamente.
 * Principio ISP (SOLID): solo contiene métodos de configuración.
 */
public interface Configurable {

    void configurarUmbral(double umbralMinimo, double umbralMaximo);

    String obtenerEstado();

    void resetear();
}