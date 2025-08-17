package com.backend_proyecto.service;

import com.backend_proyecto.entities.Reserva;

import java.util.List;

public interface ReservaService {

    List<Reserva> obtenerTodas();
    Reserva obtenerPorId(Integer id);
    Reserva guardar(Reserva reserva);
    Reserva actualizarPorId(Integer id, Reserva reservaActualizada);
    void eliminar(Integer id);
}
