package com.riego.inteligente.controller;

import com.riego.inteligente.dto.SensorHumedadRequest;
import com.riego.inteligente.dto.SensorHumedadResponse;
import com.riego.inteligente.service.SensorHumedadService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/sensores")
@CrossOrigin(origins = "*")
public class SensorHumedadController {

    private final SensorHumedadService sensorHumedadService;

    public SensorHumedadController(SensorHumedadService sensorHumedadService) {
        this.sensorHumedadService = sensorHumedadService;
    }

    // ─── POST /api/sensores — Crear sensor ────────────────────
    @PostMapping
    public ResponseEntity<SensorHumedadResponse> crearSensor(@RequestBody SensorHumedadRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(sensorHumedadService.crearSensor(request));
    }

    // ─── GET /api/sensores[?zonaId=X] — Listar todos o filtrar por zona ──
    @GetMapping
    public ResponseEntity<List<SensorHumedadResponse>> listarSensores(
            @RequestParam(required = false) String zonaId) {
        if (zonaId != null && !zonaId.isBlank()) {
            return ResponseEntity.ok(sensorHumedadService.listarPorZona(zonaId));
        }
        return ResponseEntity.ok(sensorHumedadService.listarSensores());
    }

    // ─── GET /api/sensores/{id} — Consultar uno ───────────────
    @GetMapping("/{id}")
    public ResponseEntity<SensorHumedadResponse> consultarSensor(@PathVariable String id) {
        return ResponseEntity.ok(sensorHumedadService.consultarSensor(id));
    }

    // ─── PUT /api/sensores/{id} — Actualizar ──────────────────
    @PutMapping("/{id}")
    public ResponseEntity<SensorHumedadResponse> actualizarSensor(
            @PathVariable String id, @RequestBody SensorHumedadRequest request) {
        return ResponseEntity.ok(sensorHumedadService.actualizarSensor(id, request));
    }

    // ─── DELETE /api/sensores/{id} — Eliminar ─────────────────
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarSensor(@PathVariable String id) {
        sensorHumedadService.eliminarSensor(id);
        return ResponseEntity.noContent().build();
    }

    // ─── POST /api/sensores/{id}/lectura — Lectura simple (Overload 1) ────
    @PostMapping("/{id}/lectura")
    public ResponseEntity<SensorHumedadResponse> registrarLectura(
            @PathVariable String id, @RequestBody Map<String, Double> body) {
        return ResponseEntity.ok(sensorHumedadService.registrarLectura(id, body.get("humedad")));
    }

    // ─── POST /api/sensores/{id}/lectura-completa — Lectura con metadatos (Overload 2) ────
    @PostMapping("/{id}/lectura-completa")
    public ResponseEntity<SensorHumedadResponse> registrarLecturaCompleta(
            @PathVariable String id, @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(sensorHumedadService.registrarLecturaConMetadatos(
                id,
                Double.parseDouble(body.get("humedad")),
                body.getOrDefault("unidad", "%"),
                body.getOrDefault("estacionId", "EST-001")));
    }
}