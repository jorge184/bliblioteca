package com.integradora.principal.service;

import com.integradora.principal.dto.AltaAutor;
import com.integradora.principal.dto.AutorRespuesta;
import com.integradora.principal.dto.LibroRespuesta;
import com.integradora.principal.entity.Autor;
import com.integradora.principal.repository.RepositorioAutores;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class CatalogoAutores {
    private final RepositorioAutores autores;
    private final CatalogoLibros libros;

    public CatalogoAutores(RepositorioAutores autores, CatalogoLibros libros) {
        this.autores = autores;
        this.libros = libros;
    }

    public List<AutorRespuesta> consultarAutores() {
        List<AutorRespuesta> respuesta = new ArrayList<>();
        for (Autor autor : autores.listarEnOrdenDeRegistro()) respuesta.add(describir(autor));
        return respuesta;
    }

    public List<LibroRespuesta> consultarLibrosDelAutor(Long autorId) {
        return libros.consultarLibrosPorAutor(autorId);
    }

    @Transactional
    public AutorRespuesta registrarAutor(AltaAutor datos) {
        Autor guardado = autores.save(new Autor(datos.nombre().trim(), datos.biografia()));
        return new AutorRespuesta(guardado.getId(), guardado.getNombre(), guardado.getBiografia(), List.of());
    }

    private AutorRespuesta describir(Autor autor) {
        return new AutorRespuesta(autor.getId(), autor.getNombre(), autor.getBiografia(), libros.consultarLibrosPorAutor(autor.getId()));
    }
}
