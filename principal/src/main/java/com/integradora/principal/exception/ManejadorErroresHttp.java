package com.integradora.principal.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class ManejadorErroresHttp {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> datosInvalidos(MethodArgumentNotValidException ex) {
        return respuesta(HttpStatus.BAD_REQUEST, "Los datos enviados no son válidos",
                "Verifica los campos obligatorios, tamaños y secciones permitidas.");
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, String>> jsonIncorrecto(HttpMessageNotReadableException ex) {
        return respuesta(HttpStatus.BAD_REQUEST, "No se pudo leer la solicitud",
                "El JSON está mal formado o contiene un valor incompatible.");
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> solicitudRechazada(IllegalArgumentException ex) {
        String detalle = ex.getMessage() == null ? "Revisa los datos enviados." : ex.getMessage();
        HttpStatus estado = detalle.toLowerCase().contains("no encontrado")
                ? HttpStatus.NOT_FOUND : HttpStatus.BAD_REQUEST;
        return respuesta(estado, estado == HttpStatus.NOT_FOUND
                ? "No se encontró el recurso solicitado" : "La solicitud no es válida", detalle);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> falloNoPrevisto(Exception ex) {
        return respuesta(HttpStatus.INTERNAL_SERVER_ERROR, "No se pudo completar la operación",
                "Ocurrió un problema interno. Inténtalo nuevamente.");
    }

    private ResponseEntity<Map<String, String>> respuesta(HttpStatus estado, String error, String detalle) {
        return ResponseEntity.status(estado).body(Map.of("error", error, "detalle", detalle));
    }
}
