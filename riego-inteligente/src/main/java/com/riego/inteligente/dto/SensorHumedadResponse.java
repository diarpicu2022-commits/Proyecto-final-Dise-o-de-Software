package com.riego.inteligente.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/** DTO de salida: lo que el API devuelve al cliente. CON id generado por MongoDB. */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SensorHumedadResponse {

    private String id;          // ← Response SÍ incluye el id
    private String nombre;
    private String zonaId;
    private double humedadActual;
    private double ultimaLectura;
    private boolean conexionEstablecida;
    private boolean activo;
    private boolean requiereRiego;
}