package com.example.backend_reli.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "letra")
public class Letra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(name = "url_letra", columnDefinition = "TEXT")
    private String urlLetra;

    @Column(name = "url_video", columnDefinition = "TEXT")
    private String urlVideo;

}
