package com.integradora.auxiliar.controller;

import com.integradora.auxiliar.service.ServicioMultas;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class MultasController {
    private final ServicioMultas servicio;

    public MultasController(ServicioMultas servicio) {
        this.servicio = servicio;
    }

    @GetMapping("/")
    public Map<String, String> estado() {
        return Map.of("servicio", "auxiliar", "estado", "ok");
    }

    @GetMapping("/multas/calcular")
    public ResponseEntity<Map<String, Object>> calcular(@RequestParam(required = false) String seccion,
                                                        @RequestParam(required = false) Integer diasAtraso) {
        if (diasAtraso == null || diasAtraso < 0) return error("Indica diasAtraso como un entero mayor o igual que 0.");
        if (seccion == null || seccion.isBlank()) return error("Indica una sección válida.");
        String clave = seccion.trim().toUpperCase();
        BigDecimal tarifa = servicio.consultarTarifa(clave);
        if (tarifa == null) return error("La sección indicada no existe. Consulta /secciones.");
        Map<String, Object> respuesta = new LinkedHashMap<>();
        respuesta.put("seccion", clave);
        respuesta.put("diasAtraso", diasAtraso);
        respuesta.put("multaPorDia", tarifa);
        respuesta.put("multaTotal", servicio.calcularImporte(clave, diasAtraso));
        return ResponseEntity.ok(respuesta);
    }

    private ResponseEntity<Map<String, Object>> error(String mensaje) {
        return ResponseEntity.badRequest().body(Map.of("message", mensaje));
    }
}
