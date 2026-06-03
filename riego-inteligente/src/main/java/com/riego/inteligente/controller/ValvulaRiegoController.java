package com.riego.inteligente.controller;

import com.riego.inteligente.dto.ValvulaRiegoRequest;
import com.riego.inteligente.dto.ValvulaRiegoResponse;
import com.riego.inteligente.service.ValvulaRiegoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/valvulas")
@CrossOrigin(origins = "*")
public class ValvulaRiegoController {

    private final ValvulaRiegoService valvulaRiegoService;

    public ValvulaRiegoController(ValvulaRiegoService valvulaRiegoService) {
        this.valvulaRiegoService = valvulaRiegoService;
    }

    @PostMapping
    public ResponseEntity<ValvulaRiegoResponse> crearValvula(@RequestBody ValvulaRiegoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(valvulaRiegoService.crearValvula(request));
    }

    @GetMapping
    public ResponseEntity<List<ValvulaRiegoResponse>> listarValvulas() {
        return ResponseEntity.ok(valvulaRiegoService.listarValvulas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ValvulaRiegoResponse> consultarValvula(@PathVariable String id) {
        return ResponseEntity.ok(valvulaRiegoService.consultarValvula(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ValvulaRiegoResponse> actualizarValvula(
            @PathVariable String id, @RequestBody ValvulaRiegoRequest request) {
        return ResponseEntity.ok(valvulaRiegoService.actualizarValvula(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarValvula(@PathVariable String id) {
        valvulaRiegoService.eliminarValvula(id);
        return ResponseEntity.noContent().build();
    }

    // Activar riego con duración predeterminada (Overload 1 del modelo)
    @PostMapping("/{id}/activar")
    public ResponseEntity<ValvulaRiegoResponse> activarRiego(@PathVariable String id) {
        return ResponseEntity.ok(valvulaRiegoService.activarRiego(id));
    }

    // Activar riego con duración específica (Overload 2 del modelo)
    // Body: { "duracionMinutos": 45 }
    @PostMapping("/{id}/activar-duracion")
    public ResponseEntity<ValvulaRiegoResponse> activarRiegoConDuracion(
            @PathVariable String id, @RequestBody Map<String, Integer> body) {
        return ResponseEntity.ok(valvulaRiegoService.activarRiegoConDuracion(id, body.get("duracionMinutos")));
    }

    @PostMapping("/{id}/detener")
    public ResponseEntity<ValvulaRiegoResponse> detenerRiego(@PathVariable String id) {
        return ResponseEntity.ok(valvulaRiegoService.detenerRiego(id));
    }
}