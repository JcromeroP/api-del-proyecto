package com.backend_proyecto.service.impl;

import com.backend_proyecto.entities.Habitacion;
import com.backend_proyecto.repository.HabitacionRepository;
import com.backend_proyecto.service.HabitacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HabitacionServiceImpl implements HabitacionService {

    @Autowired
    private HabitacionRepository habitacionRepository;

    @Override
    public List<Habitacion> obtenerTodas() {
        return (List<Habitacion>) habitacionRepository.findAll();
    }

    @Override
    public Optional<Habitacion> obtenerPorId(Integer id) {
        return habitacionRepository.findById(id);
    }

    @Override
    public Habitacion guardar(Habitacion habitacion) {
        return habitacionRepository.save(habitacion);
    }

    @Override
    public void eliminar(Integer id) {
        habitacionRepository.deleteById(id);
    }

}
