package com.riego.inteligente.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ValvulaRiegoRequest {
    private String nombre;
    private String zonaId;
    private double caudalLitrosPorMinuto;
    private boolean bloqueada;
}