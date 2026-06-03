package com.riego.inteligente.repository;

import com.riego.inteligente.model.HistorialRiego;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HistorialRiegoRepository extends MongoRepository<HistorialRiego, String> {
    List<HistorialRiego> findByZonaId(String zonaId);
    List<HistorialRiego> findByActivadoAutomaticamenteTrue();
}