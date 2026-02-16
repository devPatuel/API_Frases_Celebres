package com.jordipatuel.frasescelebres.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "frases")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Frase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @NotBlank
    @Size(min = 5, max = 500)
    @Column(nullable = false)
    private String texto;

    @Column(name = "fecha_programada")
    private LocalDate fechaProgramada;

    @ManyToOne
    @JoinColumn(name = "autor_id", nullable = false)
    @NotNull
    private Autor autor;

    @ManyToOne
    @JoinColumn(name = "categoria_id", nullable = false)
    @NotNull
    private Categoria categoria;

    @Column(nullable = false)
    private Long visitas = 0L;

    @OneToMany(mappedBy = "frase", cascade = CascadeType.ALL, orphanRemoval = true)
    @lombok.ToString.Exclude
    private List<Valoracion> valoraciones = new ArrayList<>();
}
