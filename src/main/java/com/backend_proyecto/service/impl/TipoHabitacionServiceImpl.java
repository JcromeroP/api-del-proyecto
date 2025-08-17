package com.backend_proyecto.service.impl;

import com.backend_proyecto.entities.TipoHabitacion;
import com.backend_proyecto.repository.TipoHabitacionRepository;
import com.backend_proyecto.service.TipoHabitacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TipoHabitacionServiceImpl implements TipoHabitacionService {

    @Autowired
    private TipoHabitacionRepository tipoHabitacionRepository;

    @Override
    public List<TipoHabitacion> findAll() {
        return (List<TipoHabitacion>) tipoHabitacionRepository.findAll();
    }

    @Override
    public Optional<TipoHabitacion> findById(Integer id) {
        return tipoHabitacionRepository.findById(id);
    }

    @Override
    public TipoHabitacion save(TipoHabitacion tipoHabitacion) {
        return tipoHabitacionRepository.save(tipoHabitacion);
    }

    @Override
    public void deleteById(Integer id) {
        tipoHabitacionRepository.deleteById(id);
    }
}
