package com.riego.inteligente.service;

import com.riego.inteligente.dto.SensorHumedadRequest;
import com.riego.inteligente.dto.SensorHumedadResponse;

import java.util.List;

/**
 * Contrato de operaciones para el sensor de humedad.
 * El Controller solo depende de esta interfaz, nunca de la implementación.
 * Bloque 14 — DIP (Inversión de Dependencias).
 */
public interface SensorHumedadService {

    SensorHumedadResponse crearSensor(SensorHumedadRequest request);

    List<SensorHumedadResponse> listarSensores();

    List<SensorHumedadResponse> listarPorZona(String zonaId);

    SensorHumedadResponse consultarSensor(String id);

    SensorHumedadResponse actualizarSensor(String id, SensorHumedadRequest request);

    void eliminarSensor(String id);

    // Registrar lectura simple — invoca Overload 1 del modelo
    SensorHumedadResponse registrarLectura(String id, double humedad);

    // Registrar lectura con metadatos — invoca Overload 2 del modelo
    SensorHumedadResponse registrarLecturaConMetadatos(String id, double humedad,
                                                       String unidad, String estacionId);
}