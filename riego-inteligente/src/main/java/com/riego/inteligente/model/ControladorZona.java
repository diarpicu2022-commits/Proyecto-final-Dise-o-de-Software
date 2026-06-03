package com.riego.inteligente.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * Controlador de zona: coordina sensor y válvula de riego.
 *
 * Bloque 5  — Herencia: extiende Dispositivo.
 * Bloque 7  — Override: ejecutarAccion() COORDINA. Tercer comportamiento diferente.
 * Bloque 14 — Composición: tiene sensorHumedadId y valvulaRiegoId (referencias por ID).
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Document(collection = "controladores_zona")
public class ControladorZona extends Dispositivo {

    private String sensorHumedadId;
    private String valvulaRiegoId;
    private String tipoCultivo;
    private String ultimaDecision;

    public ControladorZona(String nombre, String zonaId, String tipoCultivo) {
        super(nombre, zonaId);
        this.tipoCultivo = tipoCultivo;
        this.ultimaDecision = "Sin decisiones registradas";
    }

    /**
     * Override de ejecutarAccion() — Bloque 7 + Bloque 8.
     * COORDINA: tercer comportamiento distinto del método abstracto.
     */
    @Override
    public String ejecutarAccion() {
        if (!activo) return "ControladorZona [" + nombre + "] desactivado.";
        return "ControladorZona [" + nombre + "] | Zona: " + zonaId
                + " | Cultivo: " + tipoCultivo
                + " | Decisión: " + ultimaDecision;
    }

    public boolean evaluarYDecidir(double humedadActual, double umbralMinimo) {
        boolean necesitaRiego = humedadActual < umbralMinimo;
        this.ultimaDecision = necesitaRiego
                ? "RIEGO ACTIVADO - Humedad " + humedadActual + "% < Umbral " + umbralMinimo + "%"
                : "Sin riego - Humedad " + humedadActual + "% >= Umbral " + umbralMinimo + "%";
        return necesitaRiego;
    }
}