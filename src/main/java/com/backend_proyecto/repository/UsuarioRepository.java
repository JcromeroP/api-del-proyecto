package com.backend_proyecto.repository;

import com.backend_proyecto.entities.Usuario;
import org.springframework.data.repository.CrudRepository;

public interface UsuarioRepository extends CrudRepository<Usuario, Integer> {}