package com.example.backend_reli.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "usuario")
/**
 * Entidade representado no banco de dados
 *
 * @author Victor Caetano
 * @since 1.0
 */
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    // perfil
    @Lob
    @Column(nullable = true)
    private String foto;

    @Column(nullable = false)
    private String nome;
    @Column(nullable = false)
    private String sobrenome;

    // auth
    @Column(nullable = false)
    private String email;
    @Column(nullable = false)
    private String senha;

}