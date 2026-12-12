package com.integradora.principal.controller;

import com.integradora.principal.dto.AltaAutor;
import com.integradora.principal.dto.AutorRespuesta;
import com.integradora.principal.dto.LibroRespuesta;
import com.integradora.principal.service.CatalogoAutores;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/autores")
public class AutorController {
    private final CatalogoAutores catalogo;
    public AutorController(CatalogoAutores catalogo) { this.catalogo = catalogo; }

    @GetMapping
    public List<AutorRespuesta> listar() { return catalogo.consultarAutores(); }

    @GetMapping("/{id}/libros")
    public List<LibroRespuesta> librosDelAutor(@PathVariable Long id) { return catalogo.consultarLibrosDelAutor(id); }

    @PostMapping
    public ResponseEntity<AutorRespuesta> guardar(@Valid @RequestBody AltaAutor datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(catalogo.registrarAutor(datos));
    }
}
