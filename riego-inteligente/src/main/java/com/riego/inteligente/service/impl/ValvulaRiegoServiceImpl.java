package com.riego.inteligente.service.impl;

import com.riego.inteligente.dto.ValvulaRiegoRequest;
import com.riego.inteligente.dto.ValvulaRiegoResponse;
import com.riego.inteligente.exception.ValvulaBloqueadaException;
import com.riego.inteligente.model.ValvulaRiego;
import com.riego.inteligente.repository.ValvulaRiegoRepository;
import com.riego.inteligente.service.ValvulaRiegoService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ValvulaRiegoServiceImpl implements ValvulaRiegoService {

    private final ValvulaRiegoRepository valvulaRiegoRepository;

    public ValvulaRiegoServiceImpl(ValvulaRiegoRepository valvulaRiegoRepository) {
        this.valvulaRiegoRepository = valvulaRiegoRepository;
    }

    @Override
    public ValvulaRiegoResponse crearValvula(ValvulaRiegoRequest request) {
        ValvulaRiego valvula = new ValvulaRiego();
        valvula.setNombre(request.getNombre());
        valvula.setZonaId(request.getZonaId());
        valvula.setCaudalLitrosPorMinuto(request.getCaudalLitrosPorMinuto());
        valvula.setBloqueada(request.isBloqueada());
        return mapToResponse(valvulaRiegoRepository.save(valvula));
    }

    @Override
    public List<ValvulaRiegoResponse> listarValvulas() {
        return valvulaRiegoRepository.findAll().stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public ValvulaRiegoResponse consultarValvula(String id) {
        return mapToResponse(valvulaRiegoRepository.findById(id)
                .orElseThrow(() -> new ValvulaBloqueadaException("Válvula no encontrada: " + id)));
    }

    @Override
    public ValvulaRiegoResponse actualizarValvula(String id, ValvulaRiegoRequest request) {
        ValvulaRiego v = valvulaRiegoRepository.findById(id)
                .orElseThrow(() -> new ValvulaBloqueadaException("Válvula no encontrada: " + id));
        v.setNombre(request.getNombre());
        v.setZonaId(request.getZonaId());
        v.setCaudalLitrosPorMinuto(request.getCaudalLitrosPorMinuto());
        v.setBloqueada(request.isBloqueada());
        return mapToResponse(valvulaRiegoRepository.save(v));
    }

    @Override
    public void eliminarValvula(String id) {
        if (!valvulaRiegoRepository.existsById(id))
            throw new ValvulaBloqueadaException("Válvula no encontrada: " + id);
        valvulaRiegoRepository.deleteById(id);
    }

    @Override
    public ValvulaRiegoResponse activarRiego(String id) {
        ValvulaRiego v = valvulaRiegoRepository.findById(id)
                .orElseThrow(() -> new ValvulaBloqueadaException("Válvula no encontrada: " + id));
        v.activarRiego(v.getZonaId());   // Overload 1 del modelo
        return mapToResponse(valvulaRiegoRepository.save(v));
    }

    @Override
    public ValvulaRiegoResponse activarRiegoConDuracion(String id, int min) {
        ValvulaRiego v = valvulaRiegoRepository.findById(id)
                .orElseThrow(() -> new ValvulaBloqueadaException("Válvula no encontrada: " + id));
        v.activarRiego(v.getZonaId(), min);  // Overload 2 del modelo
        return mapToResponse(valvulaRiegoRepository.save(v));
    }

    @Override
    public ValvulaRiegoResponse detenerRiego(String id) {
        ValvulaRiego v = valvulaRiegoRepository.findById(id)
                .orElseThrow(() -> new ValvulaBloqueadaException("Válvula no encontrada: " + id));
        v.detenerRiego();
        return mapToResponse(valvulaRiegoRepository.save(v));
    }

    private ValvulaRiegoResponse mapToResponse(ValvulaRiego v) {
        return new ValvulaRiegoResponse(v.getId(), v.getNombre(), v.getZonaId(),
                v.isAbierta(), v.isBloqueada(), v.getDuracionRiegoMinutos(),
                v.getCaudalLitrosPorMinuto(), v.isActivo());
    }
}