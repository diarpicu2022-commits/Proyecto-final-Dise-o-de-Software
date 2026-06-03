package com.riego.inteligente.repository;

import com.riego.inteligente.model.SensorHumedad;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio MongoDB para SensorHumedad.
 * Al extender MongoRepository<SensorHumedad, String>, Spring genera automáticamente:
 *   save(), findById(), findAll(), deleteById(), existsById(), count()
 *
 * Bloque 14 — DIP: SensorHumedadServiceImpl depende de esta interfaz, no de MongoDB directo.
 */
@Repository
public interface SensorHumedadRepository extends MongoRepository<SensorHumedad, String> {

    // Spring genera la consulta desde el nombre del método:
    List<SensorHumedad> findByZonaId(String zonaId);
    List<SensorHumedad> findByActivoTrue();
    List<SensorHumedad> findByHumedadActualLessThan(double umbral);
}