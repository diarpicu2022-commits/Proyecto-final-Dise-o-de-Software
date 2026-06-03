package com.riego.inteligente.service.impl;

import com.riego.inteligente.dto.ZonaCultivoRequest;
import com.riego.inteligente.dto.ZonaCultivoResponse;
import com.riego.inteligente.exception.RecursoNoEncontradoException;
import com.riego.inteligente.model.ZonaCultivo;
import com.riego.inteligente.repository.ZonaCultivoRepository;
import com.riego.inteligente.service.ZonaCultivoService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ZonaCultivoServiceImpl implements ZonaCultivoService {

    private final ZonaCultivoRepository zonaCultivoRepository;

    public ZonaCultivoServiceImpl(ZonaCultivoRepository zonaCultivoRepository) {
        this.zonaCultivoRepository = zonaCultivoRepository;
    }

    @Override
    public ZonaCultivoResponse crearZona(ZonaCultivoRequest request) {
        ZonaCultivo zona = new ZonaCultivo(
                request.getNombre(), request.getTipoCultivo(), request.getAreaMetrosCuadrados());
        return mapToResponse(zonaCultivoRepository.save(zona));
    }

    @Override
    public List<ZonaCultivoResponse> listarZonas() {
        return zonaCultivoRepository.findAll().stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public ZonaCultivoResponse consultarZona(String id) {
        return mapToResponse(zonaCultivoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Zona no encontrada: " + id)));
    }

    @Override
    public ZonaCultivoResponse actualizarZona(String id, ZonaCultivoRequest request) {
        ZonaCultivo z = zonaCultivoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Zona no encontrada: " + id));
        z.setNombre(request.getNombre());
        z.setTipoCultivo(request.getTipoCultivo());
        z.setAreaMetrosCuadrados(request.getAreaMetrosCuadrados());
        return mapToResponse(zonaCultivoRepository.save(z));
    }

    @Override
    public void eliminarZona(String id) {
        if (!zonaCultivoRepository.existsById(id))
            throw new RecursoNoEncontradoException("Zona no encontrada: " + id);
        zonaCultivoRepository.deleteById(id);
    }

    private ZonaCultivoResponse mapToResponse(ZonaCultivo z) {
        return new ZonaCultivoResponse(z.getId(), z.getNombre(), z.getTipoCultivo(),
                z.getAreaMetrosCuadrados(), z.getSensorHumedadId(),
                z.getValvulaRiegoId(), z.isRiegoActivo());
    }
}