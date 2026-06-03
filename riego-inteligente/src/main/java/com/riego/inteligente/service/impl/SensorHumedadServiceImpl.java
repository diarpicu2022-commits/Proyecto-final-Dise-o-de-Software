package com.riego.inteligente.service.impl;

import com.riego.inteligente.dto.SensorHumedadRequest;
import com.riego.inteligente.dto.SensorHumedadResponse;
import com.riego.inteligente.exception.SensorSinConexionException;
import com.riego.inteligente.model.SensorHumedad;
import com.riego.inteligente.repository.SensorHumedadRepository;
import com.riego.inteligente.service.SensorHumedadService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SensorHumedadServiceImpl implements SensorHumedadService {

    private final SensorHumedadRepository sensorHumedadRepository;

    // Inyección por constructor (igual que el tutorial del profe)
    public SensorHumedadServiceImpl(SensorHumedadRepository sensorHumedadRepository) {
        this.sensorHumedadRepository = sensorHumedadRepository;
    }

    @Override
    public SensorHumedadResponse crearSensor(SensorHumedadRequest request) {
        // 1. Crear el objeto modelo con los datos del request
        SensorHumedad sensor = new SensorHumedad();
        sensor.setNombre(request.getNombre());
        sensor.setZonaId(request.getZonaId());
        sensor.setHumedadActual(request.getHumedadActual());
        sensor.setConexionEstablecida(request.isConexionEstablecida());
        sensor.configurarUmbral(request.getUmbralMinimo(), request.getUmbralMaximo());

        // 2. Guardar en MongoDB (save() retorna el objeto con el ID generado)
        SensorHumedad guardado = sensorHumedadRepository.save(sensor);

        // 3. Convertir a DTO de salida y retornar
        return mapToResponse(guardado);
    }

    @Override
    public List<SensorHumedadResponse> listarSensores() {
        return sensorHumedadRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<SensorHumedadResponse> listarPorZona(String zonaId) {
        return sensorHumedadRepository.findByZonaId(zonaId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public SensorHumedadResponse consultarSensor(String id) {
        SensorHumedad sensor = sensorHumedadRepository.findById(id)
                .orElseThrow(() -> new SensorSinConexionException(
                        "Sensor no encontrado con id: " + id));
        return mapToResponse(sensor);
    }

    @Override
    public SensorHumedadResponse actualizarSensor(String id, SensorHumedadRequest request) {
        SensorHumedad sensor = sensorHumedadRepository.findById(id)
                .orElseThrow(() -> new SensorSinConexionException(
                        "Sensor no encontrado con id: " + id));
        sensor.setNombre(request.getNombre());
        sensor.setZonaId(request.getZonaId());
        sensor.setConexionEstablecida(request.isConexionEstablecida());
        sensor.configurarUmbral(request.getUmbralMinimo(), request.getUmbralMaximo());
        return mapToResponse(sensorHumedadRepository.save(sensor));
    }

    @Override
    public void eliminarSensor(String id) {
        if (!sensorHumedadRepository.existsById(id)) {
            throw new SensorSinConexionException("Sensor no encontrado con id: " + id);
        }
        sensorHumedadRepository.deleteById(id);
    }

    @Override
    public SensorHumedadResponse registrarLectura(String id, double humedad) {
        SensorHumedad sensor = sensorHumedadRepository.findById(id)
                .orElseThrow(() -> new SensorSinConexionException(
                        "Sensor no encontrado con id: " + id));
        if (!sensor.isConexionEstablecida()) {
            throw new SensorSinConexionException("Sensor [" + sensor.getNombre() + "] sin conexión.");
        }
        sensor.registrarLectura(humedad);      // Overload 1 del modelo
        return mapToResponse(sensorHumedadRepository.save(sensor));
    }

    @Override
    public SensorHumedadResponse registrarLecturaConMetadatos(String id, double humedad,
                                                              String unidad, String estacionId) {
        SensorHumedad sensor = sensorHumedadRepository.findById(id)
                .orElseThrow(() -> new SensorSinConexionException(
                        "Sensor no encontrado con id: " + id));
        sensor.registrarLectura(humedad, unidad, estacionId);  // Overload 2 del modelo
        return mapToResponse(sensorHumedadRepository.save(sensor));
    }

    // ─── Método auxiliar: Model → DTO de salida ───────────────
    private SensorHumedadResponse mapToResponse(SensorHumedad sensor) {
        return new SensorHumedadResponse(
                sensor.getId(),
                sensor.getNombre(),
                sensor.getZonaId(),
                sensor.getHumedadActual(),
                sensor.getUltimaLectura(),
                sensor.isConexionEstablecida(),
                sensor.isActivo(),
                sensor.requiereRiego()
        );
    }
}