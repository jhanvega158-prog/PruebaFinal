package com.itsqmet.pruebafinal.repository;

import com.itsqmet.pruebafinal.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByUsuario(String usuario);

    List<Usuario> findByRol(String rol);

    boolean existsByUsuario(String usuario);

    boolean existsByEmail(String email);

}