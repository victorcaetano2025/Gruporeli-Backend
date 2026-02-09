package com.example.backend_reli.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "ensaio_grupo")
public class EnsaioGrupo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    

    // muitos ensaio_grupo para 1 ensaio
    @ManyToOne(optional = false)
    @JoinColumn(name = "ensaio_id", nullable = false)
    private Ensaio ensaio;

    // muitos ensaio_grupo para 1 grupo
    @ManyToOne(optional = false)
    @JoinColumn(name = "grupo_id", nullable = false)
    private Grupo grupo;
}
