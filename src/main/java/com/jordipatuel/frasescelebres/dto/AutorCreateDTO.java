package com.jordipatuel.frasescelebres.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AutorCreateDTO {

    @NotBlank
    @Size(min = 2, max = 100)
    private String nombre;

    private Integer nacimiento;

    private Integer fallecimiento;

    @NotBlank
    @Size(max = 100)
    private String profesion;
}
