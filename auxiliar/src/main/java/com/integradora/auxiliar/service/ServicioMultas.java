package com.integradora.auxiliar.service;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class ServicioMultas {
    public BigDecimal consultarTarifa(String seccion) {
        if (seccion == null) return null;
        return TarifasMulta.obtener(seccion.trim().toUpperCase());
    }

    public BigDecimal calcularImporte(String seccion, int diasAtraso) {
        BigDecimal tarifa = consultarTarifa(seccion);
        if (tarifa == null) throw new IllegalArgumentException("No existe una tarifa para la sección indicada");
        return tarifa.multiply(BigDecimal.valueOf(diasAtraso)).setScale(2, RoundingMode.HALF_UP);
    }
}
