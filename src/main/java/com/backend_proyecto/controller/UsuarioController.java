package com.backend_proyecto.controller;

import com.backend_proyecto.entities.Usuario;
import com.backend_proyecto.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping
    public List<Usuario> listarTodos() {
        return usuarioService.obtenerTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuario> buscarPorId(@PathVariable Integer id) {
        return usuarioService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Usuario crear(@RequestBody Usuario usuario) {
        return usuarioService.guardar(usuario);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Usuario> actualizarUsuario(@PathVariable Integer id, @RequestBody Usuario usuarioDetalles) {
        return usuarioService.obtenerPorId(id).map(usuarioExistente -> {
            usuarioExistente.setDni(usuarioDetalles.getDni());
            usuarioExistente.setNombres(usuarioDetalles.getNombres());
            usuarioExistente.setApellidos(usuarioDetalles.getApellidos());
            usuarioExistente.setFechaNac(usuarioDetalles.getFechaNac());
            usuarioExistente.setDireccion(usuarioDetalles.getDireccion());
            usuarioExistente.setCargo(usuarioDetalles.getCargo());
            usuarioExistente.setUsuario(usuarioDetalles.getUsuario());
            usuarioExistente.setClave(usuarioDetalles.getClave());
            Usuario usuarioActualizado = usuarioService.guardar(usuarioExistente);
            return ResponseEntity.ok(usuarioActualizado);
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        usuarioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}