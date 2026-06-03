package com.riego.inteligente.controller;

import com.riego.inteligente.dto.ZonaCultivoRequest;
import com.riego.inteligente.dto.ZonaCultivoResponse;
import com.riego.inteligente.service.ZonaCultivoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/zonas")
@CrossOrigin(origins = "*")
public class ZonaCultivoController {

    private final ZonaCultivoService zonaCultivoService;

    public ZonaCultivoController(ZonaCultivoService zonaCultivoService) {
        this.zonaCultivoService = zonaCultivoService;
    }

    @PostMapping
    public ResponseEntity<ZonaCultivoResponse> crearZona(@RequestBody ZonaCultivoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(zonaCultivoService.crearZona(request));
    }

    @GetMapping
    public ResponseEntity<List<ZonaCultivoResponse>> listarZonas() {
        return ResponseEntity.ok(zonaCultivoService.listarZonas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ZonaCultivoResponse> consultarZona(@PathVariable String id) {
        return ResponseEntity.ok(zonaCultivoService.consultarZona(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ZonaCultivoResponse> actualizarZona(
            @PathVariable String id, @RequestBody ZonaCultivoRequest request) {
        return ResponseEntity.ok(zonaCultivoService.actualizarZona(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarZona(@PathVariable String id) {
        zonaCultivoService.eliminarZona(id);
        return ResponseEntity.noContent().build();
    }
}