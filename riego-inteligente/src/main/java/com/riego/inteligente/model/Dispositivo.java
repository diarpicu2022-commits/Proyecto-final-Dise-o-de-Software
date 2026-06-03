package com.riego.inteligente.model;

import com.riego.inteligente.model.interfaces.Configurable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

/**
 * Clase abstracta base para todos los dispositivos IoT del sistema.
 * Bloque 8  — Clase abstracta: no se puede instanciar directamente.
 * Bloque 10 — Implementa la interfaz Configurable.
 * Bloque 9  — Modificadores de acceso:
 *               id           → private  (solo esta clase)
 *               nombre       → protected (accesible en subclases)
 *               zonaId       → protected
 *               activo       → protected
 *               umbralMin/Max → private con getter protected
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public abstract class Dispositivo implements Configurable {

    @Id
    private String id;

    protected String nombre;
    protected String zonaId;
    protected boolean activo = true;
    private double umbralMinimo = 0.0;
    private double umbralMaximo = 100.0;

    // Constructor con parámetros principales
    public Dispositivo(String nombre, String zonaId) {
        this.nombre = nombre;
        this.zonaId = zonaId;
        this.activo = true;
        this.umbralMinimo = 0.0;
        this.umbralMaximo = 100.0;
    }

    /**
     * Método abstracto — Bloque 8.
     * Polimorfismo Override — Bloque 7.
     * Cada subclase define su propio comportamiento:
     *   SensorHumedad  → LEE la humedad
     *   ValvulaRiego   → ACTUA (abre/cierra)
     *   ControladorZona → COORDINA sensor y válvula
     */
    public abstract String ejecutarAccion();

    // ─── Implementación de Configurable ───────────────────────

    @Override
    public void configurarUmbral(double umbralMinimo, double umbralMaximo) {
        this.umbralMinimo = umbralMinimo;
        this.umbralMaximo = umbralMaximo;
    }

    @Override
    public String obtenerEstado() {
        return "Dispositivo[" + nombre + "] | Zona: " + zonaId
                + " | Activo: " + activo
                + " | Umbral: [" + umbralMinimo + " - " + umbralMaximo + "]";
    }

    @Override
    public void resetear() {
        this.umbralMinimo = 0.0;
        this.umbralMaximo = 100.0;
        this.activo = true;
    }

    // Getters protegidos para que las subclases puedan validar sus lecturas
    protected double getUmbralMinimo() { return umbralMinimo; }
    protected double getUmbralMaximo() { return umbralMaximo; }
}