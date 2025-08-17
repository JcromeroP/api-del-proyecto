package com.backend_proyecto.service.impl;

import com.backend_proyecto.entities.Huesped;
import com.backend_proyecto.repository.HuespedRepository;
import com.backend_proyecto.service.HuespedService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HuespedServiceImpl implements HuespedService {

    @Autowired
    private HuespedRepository huespedRepo;

    @Override
    public List<Huesped> obtenerTodos() {
        return (List<Huesped>) huespedRepo.findAll();
    }

    @Override
    public Huesped guardar(Huesped huesped) {
        return huespedRepo.save(huesped);
    }

    @Override
    public Optional<Huesped> actualizarPorId(Integer id, Huesped huespedActualizado) {
        return huespedRepo.findById(id).map(huespedExistente -> {
            huespedExistente.setDni(huespedActualizado.getDni());
            huespedExistente.setNombres(huespedActualizado.getNombres());
            huespedExistente.setApellidos(huespedActualizado.getApellidos());
            huespedExistente.setFechaNac(huespedActualizado.getFechaNac());
            huespedExistente.setDireccion(huespedActualizado.getDireccion());
            huespedExistente.setProfesion(huespedActualizado.getProfesion());
            return huespedRepo.save(huespedExistente);
        });
    }


    @Override
    public Optional<Huesped> obtenerPorId(Integer id) {
        return huespedRepo.findById(id);
    }

    @Override
    public void eliminar(Integer id) {
        huespedRepo.deleteById(id);
    }
}
