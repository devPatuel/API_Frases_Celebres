package com.jordipatuel.frasescelebres.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "autores")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Autor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @NotBlank
    @Size(min = 2, max = 100)
    @Column(nullable = false, unique = true)
    private String nombre;

    @Min(-9999)
    @Max(9999)
    private Integer nacimiento;

    @Min(-9999)
    @Max(9999)
    private Integer fallecimiento;

    @NotBlank
    @Size(max = 100)
    private String profesion;

    @OneToMany(mappedBy = "autor", cascade = CascadeType.ALL)
    private List<Frase> frases;
}
