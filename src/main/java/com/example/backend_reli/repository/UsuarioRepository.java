package com.example.backend_reli.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.backend_reli.model.Usuario;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // buscar usuário por email (login)
    Optional<Usuario> findByEmail(String email);

    // verifica se email já existe
    boolean existsByEmail(String email);
}
