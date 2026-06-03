package com.riego.inteligente.model;

import com.riego.inteligente.exception.ValvulaBloqueadaException;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * Válvula de riego controlada electrónicamente.
 *
 * Bloque 5  — Herencia: extiende Dispositivo.
 * Bloque 7  — Override: ejecutarAccion() ACTÚA (abre/cierra). Diferente al sensor.
 * Bloque 7  — Overload: activarRiego() con duración default y con duración específica.
 * Bloque 13 — Lanza ValvulaBloqueadaException si hay falla mecánica.
 * Bloque 14 — LSP: puede reemplazar a Dispositivo sin romper el sistema.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Document(collection = "valvulas_riego")
public class ValvulaRiego extends Dispositivo {

    private boolean abierta;
    private boolean bloqueada;
    private int duracionRiegoMinutos;
    private double caudalLitrosPorMinuto;

    public ValvulaRiego(String nombre, String zonaId, double caudalLitrosPorMinuto) {
        super(nombre, zonaId);
        this.abierta = false;
        this.bloqueada = false;
        this.duracionRiegoMinutos = 0;
        this.caudalLitrosPorMinuto = caudalLitrosPorMinuto;
    }

    /**
     * Override de ejecutarAccion() — Bloque 7 + Bloque 8.
     * ACTÚA sobre el hardware: informa el estado de la válvula.
     * Comportamiento DIFERENTE al SensorHumedad.
     */
    @Override
    public String ejecutarAccion() {
        if (bloqueada) {
            throw new ValvulaBloqueadaException(
                    "Válvula [" + nombre + "] bloqueada mecánicamente. Requiere mantenimiento.");
        }
        if (!activo) {
            return "Válvula [" + nombre + "] desactivada.";
        }
        String estado = abierta ? "ABIERTA - Riego ACTIVO" : "CERRADA - Riego inactivo";
        return "Válvula [" + nombre + "]: " + estado + " | Caudal: " + caudalLitrosPorMinuto + " L/min";
    }

    /**
     * Overload 1 — activa riego con duración predeterminada (20 min).
     * @param zonaId zona donde se activa el riego
     */
    public void activarRiego(String zonaId) {
        if (bloqueada) {
            throw new ValvulaBloqueadaException("Válvula bloqueada en zona " + zonaId);
        }
        this.abierta = true;
        this.duracionRiegoMinutos = 20;
    }

    /**
     * Overload 2 — activa riego con duración específica.
     * Mismo nombre que el overload 1, con parámetro adicional.
     * @param zonaId          zona donde se activa
     * @param duracionMinutos tiempo en minutos que permanecerá activo
     */
    public void activarRiego(String zonaId, int duracionMinutos) {
        if (bloqueada) {
            throw new ValvulaBloqueadaException("Válvula bloqueada en zona " + zonaId);
        }
        this.abierta = true;
        this.duracionRiegoMinutos = duracionMinutos;
    }

    public void detenerRiego() {
        this.abierta = false;
        this.duracionRiegoMinutos = 0;
    }
}