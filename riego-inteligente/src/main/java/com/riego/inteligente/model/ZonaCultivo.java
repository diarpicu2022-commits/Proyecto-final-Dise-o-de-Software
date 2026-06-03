package com.riego.inteligente.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * Zona de cultivo de la finca.
 *
 * Bloque 14 — Composición: ZonaCultivo TIENE dispositivos (por ID).
 *   NO hereda de Dispositivo porque una zona NO ES un dispositivo.
 *   "Favorece la composición sobre la herencia."
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "zonas_cultivo")
public class ZonaCultivo {

    @Id
    private String id;
    private String nombre;
    private String tipoCultivo;
    private double areaMetrosCuadrados;

    // Composición por referencia — Bloque 14
    private String sensorHumedadId;
    private String valvulaRiegoId;
    private String controladorZonaId;
    private boolean riegoActivo;

    public ZonaCultivo(String nombre, String tipoCultivo, double areaMetrosCuadrados) {
        this.nombre = nombre;
        this.tipoCultivo = tipoCultivo;
        this.areaMetrosCuadrados = areaMetrosCuadrados;
        this.riegoActivo = false;
    }

    public void activarRiego() { this.riegoActivo = true; }
    public void detenerRiego() { this.riegoActivo = false; }

    public String obtenerResumen() {
        return "Zona [" + nombre + "] | Cultivo: " + tipoCultivo
                + " | Área: " + areaMetrosCuadrados + " m²"
                + " | Riego: " + (riegoActivo ? "ACTIVO" : "INACTIVO");
    }
}