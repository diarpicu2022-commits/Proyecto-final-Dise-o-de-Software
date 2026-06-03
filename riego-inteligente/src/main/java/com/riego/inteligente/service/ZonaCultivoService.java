package com.riego.inteligente.service;

import com.riego.inteligente.dto.ZonaCultivoRequest;
import com.riego.inteligente.dto.ZonaCultivoResponse;
import java.util.List;

public interface ZonaCultivoService {
    ZonaCultivoResponse crearZona(ZonaCultivoRequest request);
    List<ZonaCultivoResponse> listarZonas();
    ZonaCultivoResponse consultarZona(String id);
    ZonaCultivoResponse actualizarZona(String id, ZonaCultivoRequest request);
    void eliminarZona(String id);
}