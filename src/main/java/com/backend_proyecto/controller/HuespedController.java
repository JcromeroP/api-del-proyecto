package com.backend_proyecto.controller;

import com.backend_proyecto.entities.Huesped;
import com.backend_proyecto.service.HuespedService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/huespedes")
@CrossOrigin(origins = "*")
public class HuespedController {

    @Autowired
    private HuespedService huespedService;

    @GetMapping
    public List<Huesped> listarTodos() {
        return huespedService.obtenerTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Huesped> buscarPorId(@PathVariable Integer id) {
        return huespedService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Huesped crear(@RequestBody Huesped huesped) {
        return huespedService.guardar(huesped);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Huesped> actualizarPorId(@PathVariable Integer id, @RequestBody Huesped huesped) {
        return huespedService.actualizarPorId(id, huesped)
                .map(updatedHuesped -> ResponseEntity.ok().body(updatedHuesped))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        huespedService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
