package com.jordipatuel.frasescelebres.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AutorDTO {
    private Long id;
    private String nombre;
    private Integer nacimiento;
    private Integer fallecimiento;
    private String profesion;
}
