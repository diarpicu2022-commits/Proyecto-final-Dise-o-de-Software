package com.riego.inteligente.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

/**
 * Registro histórico de cada evento de riego.
 * Bloque 13 — Persistencia: almacenamiento permanente en MongoDB.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "historial_riego")
public class HistorialRiego {

    @Id
    private String id;
    private String zonaId;
    private String zonaNombre;
    private LocalDateTime fechaInicio;
    private LocalDateTime fechaFin;
    private double humedadAntes;
    private double humedadDespues;
    private int duracionMinutos;
    private String motivoActivacion;
    private boolean activadoAutomaticamente;

    public HistorialRiego(String zonaId, String zonaNombre, double humedadAntes,
                          String motivoActivacion, boolean activadoAutomaticamente) {
        this.zonaId = zonaId;
        this.zonaNombre = zonaNombre;
        this.humedadAntes = humedadAntes;
        this.motivoActivacion = motivoActivacion;
        this.activadoAutomaticamente = activadoAutomaticamente;
        this.fechaInicio = LocalDateTime.now();
    }

    public void finalizarRiego(double humedadDespues, int duracionMinutos) {
        this.fechaFin = LocalDateTime.now();
        this.humedadDespues = humedadDespues;
        this.duracionMinutos = duracionMinutos;
    }

    public String generarResumen() {
        return "Riego [" + id + "] | Zona: " + zonaNombre
                + " | Inicio: " + fechaInicio
                + " | Duración: " + duracionMinutos + " min"
                + " | Humedad: " + humedadAntes + "% → " + humedadDespues + "%";
    }
}