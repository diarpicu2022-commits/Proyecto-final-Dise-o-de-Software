package com.riego.inteligente.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/** DTO de entrada: lo que el cliente envía para crear/actualizar un sensor. Sin id. */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SensorHumedadRequest {

    private String nombre;
    private String zonaId;
    private double humedadActual;
    private boolean conexionEstablecida;
    private double umbralMinimo;
    private double umbralMaximo;
}