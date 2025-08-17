package com.backend_proyecto.service.impl;

import com.backend_proyecto.entities.Usuario;
import com.backend_proyecto.repository.UsuarioRepository;
import com.backend_proyecto.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepo;

    @Override
    public List<Usuario> obtenerTodos() {
        return (List<Usuario>) usuarioRepo.findAll();
    }

    @Override
    public Usuario guardar(Usuario usuario) {
        return usuarioRepo.save(usuario);
    }

    @Override
    public Optional<Usuario> obtenerPorId(Integer id) {
        return usuarioRepo.findById(id);
    }

    @Override
    public Optional<Usuario> actualizarUsuario(Integer id, Usuario usuario) {
        return usuarioRepo.findById(id).map(usuarioExistente -> {
            usuarioExistente.setDni(usuario.getDni());
            usuarioExistente.setNombres(usuario.getNombres());
            usuarioExistente.setApellidos(usuario.getApellidos());
            usuarioExistente.setFechaNac(usuario.getFechaNac());
            usuarioExistente.setDireccion(usuario.getDireccion());
            usuarioExistente.setCargo(usuario.getCargo());
            usuarioExistente.setUsuario(usuario.getUsuario());
            usuarioExistente.setClave(usuario.getClave());
            return usuarioRepo.save(usuarioExistente);
        });
    }

    @Override
    public void eliminar(Integer id) {
        usuarioRepo.deleteById(id);
    }
}

