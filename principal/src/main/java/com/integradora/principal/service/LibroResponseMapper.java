package com.integradora.principal.service;

import com.integradora.principal.dto.LibroRespuesta;
import com.integradora.principal.dto.ResumenAutor;
import com.integradora.principal.entity.Autor;
import com.integradora.principal.entity.Libro;
import com.integradora.principal.service.multas.ClienteMultas;

public class LibroResponseMapper {
    private final ClienteMultas tarifas;

    public LibroResponseMapper(ClienteMultas tarifas) {
        this.tarifas = tarifas;
    }

    public LibroRespuesta crearRespuesta(Libro libro) {
        Autor autor = libro.getAutor();
        ResumenAutor resumen = new ResumenAutor(autor.getId(), autor.getNombre());
        return new LibroRespuesta(libro.getId(), libro.getTitulo(), libro.getSeccion(), resumen,
                tarifas.consultarTarifa(libro.getSeccion()));
    }
}
