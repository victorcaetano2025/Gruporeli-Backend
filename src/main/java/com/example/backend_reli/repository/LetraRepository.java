package com.example.backend_reli.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.backend_reli.model.Letra;

public interface LetraRepository extends JpaRepository<Letra, Long> {
    // sem métodos extras por enquanto
}
