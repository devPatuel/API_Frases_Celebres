package com.jordipatuel.frasescelebres.dto;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FraseDTO {
    private Long id;
    private String texto;
    private LocalDate fechaProgramada;
    private Long autorId;
    private String autorNombre;
    private Long categoriaId;
    private String categoriaNombre;
    private Long visitas;
    private Long cantidadVotos;
}
