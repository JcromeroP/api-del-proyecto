package com.backend_proyecto.service;

import com.backend_proyecto.entities.Huesped;

import java.util.List;
import java.util.Optional;

public interface HuespedService {
    List<Huesped> obtenerTodos();
    Huesped guardar(Huesped huesped);
    Optional<Huesped> actualizarPorId(Integer id, Huesped huespedActualizado);
    Optional<Huesped> obtenerPorId(Integer id);
    void eliminar(Integer id);
}
