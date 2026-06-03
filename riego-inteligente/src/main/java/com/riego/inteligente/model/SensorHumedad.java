package com.riego.inteligente.model;

import com.riego.inteligente.exception.SensorSinConexionException;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * Sensor IoT de humedad del suelo.
 *
 * Bloque 5  — Herencia: extiende Dispositivo.
 * Bloque 7  — Override: ejecutarAccion() LEE la humedad.
 * Bloque 7  — Overload: registrarLectura() con 1 y con 3 parámetros.
 * Bloque 13 — Lanza SensorSinConexionException si no hay conexión.
 *
 * @Document → los objetos se guardan en la colección "sensores_humedad" de MongoDB.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Document(collection = "sensores_humedad")
public class SensorHumedad extends Dispositivo {

    private double humedadActual;
    private double ultimaLectura;
    private boolean conexionEstablecida;

    // Constructor con parámetros principales
    public SensorHumedad(String nombre, String zonaId) {
        super(nombre, zonaId);
        this.humedadActual = 0.0;
        this.ultimaLectura = 0.0;
        this.conexionEstablecida = true;
        this.configurarUmbral(30.0, 80.0);
    }

    /**
     * Override de ejecutarAccion() — Bloque 7 + Bloque 8.
     * LEE la humedad actual. Diferente al de ValvulaRiego y ControladorZona.
     */
    @Override
    public String ejecutarAccion() {
        if (!conexionEstablecida) {
            throw new SensorSinConexionException(
                    "Sensor [" + nombre + "] sin conexión activa. Verifique el dispositivo.");
        }
        return "Lectura [" + nombre + "]: Humedad = " + humedadActual + "%";
    }

    /**
     * Overload 1 — registra lectura simple.
     * @param valor porcentaje de humedad (0.0 - 100.0)
     */
    public void registrarLectura(double valor) {
        this.ultimaLectura = this.humedadActual;
        this.humedadActual = valor;
    }

    /**
     * Overload 2 — registra lectura con metadatos de estación.
     * Mismo nombre, diferentes parámetros → Polimorfismo Overload.
     * @param valor      porcentaje de humedad
     * @param unidad     unidad de medida (ej: "%", "cbar")
     * @param estacionId identificador de la estación IoT
     */
    public void registrarLectura(double valor, String unidad, String estacionId) {
        this.ultimaLectura = this.humedadActual;
        this.humedadActual = valor;
        System.out.println("Estación [" + estacionId + "] | Unidad [" + unidad + "] | Valor: " + valor);
    }

    /**
     * Evalúa si la humedad está por debajo del umbral mínimo.
     * Si retorna true, el sistema activará automáticamente el riego.
     */
    public boolean requiereRiego() {
        return humedadActual < getUmbralMinimo();
    }
}