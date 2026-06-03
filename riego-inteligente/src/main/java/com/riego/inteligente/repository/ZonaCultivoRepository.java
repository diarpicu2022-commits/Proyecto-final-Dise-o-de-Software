package com.riego.inteligente.repository;

import com.riego.inteligente.model.ZonaCultivo;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ZonaCultivoRepository extends MongoRepository<ZonaCultivo, String> {
    List<ZonaCultivo> findByTipoCultivo(String tipoCultivo);
    List<ZonaCultivo> findByRiegoActivoTrue();
}