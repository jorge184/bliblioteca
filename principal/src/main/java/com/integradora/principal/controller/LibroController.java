package com.integradora.principal.controller;

import com.integradora.principal.dto.AltaLibro;
import com.integradora.principal.dto.LibroRespuesta;
import com.integradora.principal.service.CatalogoLibros;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/libros")
public class LibroController {
    private final CatalogoLibros catalogo;
    public LibroController(CatalogoLibros catalogo) { this.catalogo = catalogo; }

    @GetMapping
    public List<LibroRespuesta> listar() { return catalogo.consultarLibros(); }
    @GetMapping("/{id}")
    public LibroRespuesta detalle(@PathVariable Long id) { return catalogo.consultarLibroPorId(id); }
    @PostMapping
    public ResponseEntity<LibroRespuesta> guardar(@Valid @RequestBody AltaLibro datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(catalogo.registrarLibro(datos));
    }
}
