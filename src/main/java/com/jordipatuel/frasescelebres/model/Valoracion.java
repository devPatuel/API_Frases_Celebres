package com.jordipatuel.frasescelebres.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "valoraciones", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"frase_id", "usuario_id"})
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Valoracion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private boolean esLike; // true = like, false = dislike

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "frase_id", nullable = false)
    @lombok.ToString.Exclude
    private Frase frase;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;
}