package com.backend_proyecto.service;

import com.backend_proyecto.entities.Habitacion;

import java.util.List;
import java.util.Optional;

public interface HabitacionService {
    List<Habitacion> obtenerTodas();
    Optional<Habitacion> obtenerPorId(Integer id);
    Habitacion guardar(Habitacion habitacion);
    void eliminar(Integer id);
}
