package com.riego.inteligente.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ZonaCultivoRequest {
    private String nombre;
    private String tipoCultivo;
    private double areaMetrosCuadrados;
}