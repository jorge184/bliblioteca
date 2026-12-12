package com.integradora.auxiliar.service;

import java.math.BigDecimal;
import java.util.Map;

final class TarifasMulta {
    private static final Map<String, BigDecimal> VALORES = Map.ofEntries(
            Map.entry("GENERAL", new BigDecimal("0.75")), Map.entry("INFANTIL", new BigDecimal("0.35")),
            Map.entry("REFERENCIA", new BigDecimal("1.25")), Map.entry("ACADEMICA", new BigDecimal("1.10")),
            Map.entry("TECNOLOGIA", new BigDecimal("0.90")), Map.entry("LITERATURA", new BigDecimal("0.60")));

    private TarifasMulta() {
    }

    static BigDecimal obtener(String seccion) {
        return VALORES.get(seccion);
    }
}
