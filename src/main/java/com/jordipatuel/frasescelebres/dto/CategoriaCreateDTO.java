package com.jordipatuel.frasescelebres.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoriaCreateDTO {

    @NotBlank
    @Size(min = 2, max = 50)
    private String nombre;
}
