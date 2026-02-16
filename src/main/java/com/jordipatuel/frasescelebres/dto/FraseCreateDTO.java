package com.jordipatuel.frasescelebres.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FraseCreateDTO {

    @NotBlank
    @Size(min = 5, max = 500)
    private String texto;

    private LocalDate fechaProgramada;

    @NotNull
    private Long autorId;

    @NotNull
    private Long categoriaId;
}
