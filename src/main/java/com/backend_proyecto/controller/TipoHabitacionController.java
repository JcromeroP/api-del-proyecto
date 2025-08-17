package com.backend_proyecto.controller;

import com.backend_proyecto.entities.TipoHabitacion;
import com.backend_proyecto.service.TipoHabitacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tipos")
public class TipoHabitacionController {

    @Autowired
    private TipoHabitacionService tipoHabitacionService;

    @GetMapping
    public List<TipoHabitacion> getAll() {
        return tipoHabitacionService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TipoHabitacion> getById(@PathVariable Integer id) {
        return tipoHabitacionService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public TipoHabitacion create(@RequestBody TipoHabitacion tipoHabitacion) {
        return tipoHabitacionService.save(tipoHabitacion);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TipoHabitacion> update(@PathVariable Integer id, @RequestBody TipoHabitacion tipoHabitacionDetails) {
        return tipoHabitacionService.findById(id)
                .map(existingTipo -> {
                    existingTipo.setNombreTipo(tipoHabitacionDetails.getNombreTipo());
                    existingTipo.setLimitePersonas(tipoHabitacionDetails.getLimitePersonas());
                    // Si quieres actualizar las habitaciones, se necesita lógica adicional
                    TipoHabitacion updated = tipoHabitacionService.save(existingTipo);
                    return ResponseEntity.ok(updated);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (tipoHabitacionService.findById(id).isPresent()) {
            tipoHabitacionService.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}