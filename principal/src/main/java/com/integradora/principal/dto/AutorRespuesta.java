package com.integradora.principal.dto;

import com.integradora.principal.dto.LibroRespuesta;

import java.util.List;

public record AutorRespuesta(Long id, String nombre, String biografia, List<LibroRespuesta> libros) {
}
