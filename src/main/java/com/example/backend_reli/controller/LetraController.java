package com.example.backend_reli.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.backend_reli.model.Letra;
import com.example.backend_reli.service.LetraService;

@RestController
@RequestMapping("/letras")
public class LetraController {

   
    @Autowired
    private final LetraService letraService;

    // Injeção por construtor
    public LetraController(LetraService letraService) {
        this.letraService = letraService;
    }

    // 🔹 GET /letras
    @GetMapping
    public ResponseEntity<List<Letra>> listarTodas() {
        return ResponseEntity.ok(letraService.listarTodas());
    }

    // 🔹 GET /letras/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Letra> buscarPorId(@PathVariable Long id) {
        return letraService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Letra> criar(@RequestBody Letra letra) {
        letra.setId(null); // FORÇA CREATE
        return ResponseEntity.ok(letraService.salvar(letra));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Letra> atualizar(
            @PathVariable Long id,
            @RequestBody Letra letraAtualizada) {
        return letraService.buscarPorId(id)
                .map(letraExistente -> {
                    letraExistente.setName(letraAtualizada.getName());
                    letraExistente.setUrlLetra(letraAtualizada.getUrlLetra());
                    letraExistente.setUrlVideo(letraAtualizada.getUrlVideo());

                    Letra salva = letraService.salvar(letraExistente);
                    return ResponseEntity.ok(salva);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarPorId(@PathVariable Long id) {
        if (letraService.buscarPorId(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        letraService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}