package com.integradora.principal.dto;

import java.math.BigDecimal;

public record LibroRespuesta(Long id, String titulo, String seccion, ResumenAutor autor, BigDecimal multaPorDia) {
}
