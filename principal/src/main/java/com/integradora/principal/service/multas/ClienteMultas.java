package com.integradora.principal.service.multas;

import com.integradora.principal.service.multas.SeccionesPermitidas;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.Map;

@Service
public class ClienteMultas {
    private final RestClient cliente;

    public ClienteMultas(@Value("${aux.url}") String urlAuxiliar) {
        SimpleClientHttpRequestFactory tiempos = new SimpleClientHttpRequestFactory();
        tiempos.setConnectTimeout(Duration.ofSeconds(2));
        tiempos.setReadTimeout(Duration.ofSeconds(3));
        cliente = RestClient.builder().baseUrl(urlAuxiliar).requestFactory(tiempos).build();
    }

    public BigDecimal consultarTarifa(String seccion) {
        if (!SeccionesPermitidas.contiene(seccion)) return null;
        try {
            Object cuerpo = cliente.get().uri(uri -> uri.path("/multas/calcular")
                            .queryParam("seccion", seccion.trim().toUpperCase()).queryParam("diasAtraso", 0).build())
                    .retrieve().body(Object.class);
            return leerNumero(cuerpo);
        } catch (RuntimeException ex) {
            return null;
        }
    }

    private BigDecimal leerNumero(Object cuerpo) {
        if (!(cuerpo instanceof Map<?, ?> mapa)) return null;
        Object valor = mapa.get("multaPorDia");
        return valor instanceof Number numero ? new BigDecimal(numero.toString()) : null;
    }
}
