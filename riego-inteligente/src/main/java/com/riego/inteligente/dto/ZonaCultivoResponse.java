package com.riego.inteligente.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ZonaCultivoResponse {
    private String id;
    private String nombre;
    private String tipoCultivo;
    private double areaMetrosCuadrados;
    private String sensorHumedadId;
    private String valvulaRiegoId;
    private boolean riegoActivo;
}