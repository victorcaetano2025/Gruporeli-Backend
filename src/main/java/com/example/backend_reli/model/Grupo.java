package com.example.backend_reli.model;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "grupo")
/**
 * Grupo onde tem a data de criação nome e id do dono
 * 
 * @author Victor Caetano
 * @since 1.0
 */
public class Grupo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // nome do grupo
    private String nome;

    @Column(name = "criado_em")
    @JsonFormat(pattern = "dd/MM/yyyy HH:mm")
    private LocalDateTime criadoEm;

    // muitos usuarios para 1 grupo
    // coluna-nome=Id_done não pode ser nulo
    @ManyToOne
    @JoinColumn(name = "dono_id", nullable = false)
    private Usuario usuario;
}
