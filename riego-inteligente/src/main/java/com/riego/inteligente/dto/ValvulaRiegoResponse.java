package com.riego.inteligente.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ValvulaRiegoResponse {
    private String id;
    private String nombre;
    private String zonaId;
    private boolean abierta;
    private boolean bloqueada;
    private int duracionRiegoMinutos;
    private double caudalLitrosPorMinuto;
    private boolean activo;
}