package com.riego.inteligente.service;

import com.riego.inteligente.dto.ValvulaRiegoRequest;
import com.riego.inteligente.dto.ValvulaRiegoResponse;
import java.util.List;

public interface ValvulaRiegoService {
    ValvulaRiegoResponse crearValvula(ValvulaRiegoRequest request);
    List<ValvulaRiegoResponse> listarValvulas();
    ValvulaRiegoResponse consultarValvula(String id);
    ValvulaRiegoResponse actualizarValvula(String id, ValvulaRiegoRequest request);
    void eliminarValvula(String id);
    ValvulaRiegoResponse activarRiego(String id);                         // Overload 1
    ValvulaRiegoResponse activarRiegoConDuracion(String id, int min);    // Overload 2
    ValvulaRiegoResponse detenerRiego(String id);
}