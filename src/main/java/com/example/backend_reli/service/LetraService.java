package com.example.backend_reli.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.backend_reli.model.Letra;
import com.example.backend_reli.repository.LetraRepository;

@Service
public class LetraService {

    private final LetraRepository letraRepository;

    // Injeção por construtor (boa prática)
    public LetraService(LetraRepository letraRepository) {
        this.letraRepository = letraRepository;
    }

    public Optional<Letra> buscarPorId(Long id) {
        return letraRepository.findById(id);
    }

    public List<Letra> listarTodas() {
        return letraRepository.findAll();
    }

    public Letra salvar(Letra letra) {
        return letraRepository.save(letra);
    }

    public void deletar(Long id) {
        letraRepository.deleteById(id);
    }
}
