package com.integradora.principal.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "libros")
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 200)
    private String titulo;
    @Column(nullable = false, length = 20)
    private String seccion;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "autor_id", nullable = false)
    private Autor autor;

    protected Libro() {
    }

    public Libro(String titulo, String seccion, Autor autor) {
        this.titulo = titulo == null ? "" : titulo.trim();
        this.seccion = seccion;
        this.autor = autor;
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getSeccion() {
        return seccion;
    }

    public Autor getAutor() {
        return autor;
    }
}
