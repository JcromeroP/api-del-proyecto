package com.backend_proyecto.service;

import com.backend_proyecto.entities.Usuario;

import java.util.List;
import java.util.Optional;

public interface UsuarioService {
    List<Usuario> obtenerTodos();
    Usuario guardar(Usuario usuario);
    Optional<Usuario> obtenerPorId(Integer id);
    Optional<Usuario> actualizarUsuario(Integer id, Usuario usuario);
    void eliminar(Integer id);
}