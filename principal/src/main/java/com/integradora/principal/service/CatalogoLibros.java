package com.integradora.principal.service;

import com.integradora.principal.dto.AltaLibro;
import com.integradora.principal.dto.LibroRespuesta;
import com.integradora.principal.entity.Autor;
import com.integradora.principal.entity.Libro;
import com.integradora.principal.repository.RepositorioAutores;
import com.integradora.principal.repository.RepositorioLibros;
import com.integradora.principal.service.LibroResponseMapper;
import com.integradora.principal.service.multas.ClienteMultas;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class CatalogoLibros {
    private final RepositorioAutores autores;
    private final RepositorioLibros libros;
    private final LibroResponseMapper salida;

    public CatalogoLibros(RepositorioAutores autores, RepositorioLibros libros, ClienteMultas multas) {
        this.autores = autores;
        this.libros = libros;
        this.salida = new LibroResponseMapper(multas);
    }

    public List<LibroRespuesta> consultarLibros() {
        return convertir(libros.listarConAutor());
    }

    public LibroRespuesta consultarLibroPorId(Long id) {
        Libro libro = libros.findById(id).orElseThrow(() -> new IllegalArgumentException("Libro no encontrado"));
        return salida.crearRespuesta(libro);
    }

    public List<LibroRespuesta> consultarLibrosPorAutor(Long autorId) {
        asegurarAutor(autorId);
        return convertir(libros.listarDelAutor(autorId));
    }

    @Transactional
    public LibroRespuesta registrarLibro(AltaLibro datos) {
        Autor autor = autores.findById(datos.autorId()).orElseThrow(() -> new IllegalArgumentException("Autor no encontrado"));
        Libro nuevo = new Libro(datos.titulo().trim(), datos.seccion(), autor);
        return salida.crearRespuesta(libros.save(nuevo));
    }

    private void asegurarAutor(Long id) {
        if (id == null || !autores.existsById(id)) throw new IllegalArgumentException("Autor no encontrado");
    }

    private List<LibroRespuesta> convertir(List<Libro> datos) {
        List<LibroRespuesta> resultado = new ArrayList<>(datos.size());
        for (Libro libro : datos) resultado.add(salida.crearRespuesta(libro));
        return resultado;
    }
}
