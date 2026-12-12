package com.integradora.principal.service.multas;

import java.util.Set;

public final class SeccionesPermitidas {
    private static final Set<String> VALORES = Set.of("GENERAL", "INFANTIL", "REFERENCIA", "ACADEMICA", "TECNOLOGIA", "LITERATURA");

    private SeccionesPermitidas() {
    }

    public static boolean contiene(String texto) {
        return texto != null && VALORES.contains(texto.trim().toUpperCase());
    }
}
