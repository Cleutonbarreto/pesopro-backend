package com.pesopro.app.repositories;

import com.pesopro.app.entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {


    Optional<Usuario> findByEmail(String email);

    boolean existsByEmail(String email);

}
