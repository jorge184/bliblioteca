package com.integradora.principal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record AltaLibro(
        @NotBlank @Size(max = 200) String titulo,
        @NotBlank @Pattern(regexp = "GENERAL|INFANTIL|REFERENCIA|ACADEMICA|TECNOLOGIA|LITERATURA", message = "La sección indicada no está disponible. Consulta /secciones.") String seccion,
        @NotNull Long autorId) {
}
