package com.integradora.principal.dto;

import jakarta.validation.constraints.*;

public record AltaAutor(@NotBlank @Size(max = 150) String nombre, @Size(max = 500) String biografia) {
}
