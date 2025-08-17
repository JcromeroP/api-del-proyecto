package com.backend_proyecto.service;

import com.backend_proyecto.entities.TipoHabitacion;

import java.util.List;
import java.util.Optional;

public interface TipoHabitacionService {
    List<TipoHabitacion> findAll();
    Optional<TipoHabitacion> findById(Integer id);
    TipoHabitacion save(TipoHabitacion tipoHabitacion);
    void deleteById(Integer id);
}
