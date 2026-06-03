package com.riego.inteligente.repository;

import com.riego.inteligente.model.ValvulaRiego;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ValvulaRiegoRepository extends MongoRepository<ValvulaRiego, String> {
    List<ValvulaRiego> findByZonaId(String zonaId);
    List<ValvulaRiego> findByAbiertaTrue();
    List<ValvulaRiego> findByBloqueadaTrue();
}