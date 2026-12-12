package com.integradora.principal.repository;

import com.integradora.principal.entity.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface RepositorioLibros extends JpaRepository<Libro, Long> {
    @Query("select libro from Libro libro join fetch libro.autor order by libro.id")
    List<Libro> listarConAutor();

    @Query("select libro from Libro libro join fetch libro.autor where libro.autor.id = :autorId order by libro.id")
    List<Libro> listarDelAutor(@Param("autorId") Long autorId);
}
